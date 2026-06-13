import json
import re
from bs4 import BeautifulSoup
from scrapling import StealthyFetcher

class FrAnimeScraper:
    def __init__(self):
        self.base_url = "https://franime.fr"
        self.fetcher = StealthyFetcher()

    def _fetch_next_data(self, url):
        page = self.fetcher.fetch(url)
        if page.status != 200:
            return None

        script = page.xpath('//script[@id="__NEXT_DATA__"]/text()').get()
        if script:
            return json.loads(script)
        return None

    def get_home(self):
        data = self._fetch_next_data(self.base_url)
        if not data: return None

        # Typically in data['props']['pageProps']
        props = data.get('props', {}).get('pageProps', {})

        home_data = {
            "featured": self._parse_animes(props.get('featuredAnimes', [])),
            "last_episodes": self._parse_episodes(props.get('lastEpisodes', [])),
            "most_liked": self._parse_animes(props.get('mostLikedAnimes', [])),
            "last_added": self._parse_animes(props.get('lastAddedAnimes', [])),
            "this_season": self._parse_animes(props.get('seasonalAnimes', []))
        }
        return home_data

    def _parse_animes(self, animes_raw):
        return [{
            "title": a.get("titles", {}).get("fr", a.get("titles", {}).get("en", "")),
            "slug": a.get("slug", ""),
            "poster": a.get("poster", "")
        } for a in animes_raw]

    def _parse_episodes(self, eps_raw):
        return [{
            "anime_title": e.get("animeTitle", ""),
            "episode_num": e.get("number", 0),
            "slug": e.get("animeSlug", ""),
            "poster": e.get("poster", ""),
            "lang": e.get("lang", "VOSTFR")
        } for e in eps_raw]

    def search(self, query, page_num=1):
        url = f"{self.base_url}/recherche?search={query}&page={page_num}"
        data = self._fetch_next_data(url)
        if not data: return []

        animes = data.get('props', {}).get('pageProps', {}).get('animes', [])
        return self._parse_animes(animes)

    def get_anime_detail(self, slug):
        url = f"{self.base_url}/anime/{slug}"
        data = self._fetch_next_data(url)
        if not data: return None

        anime = data.get('props', {}).get('pageProps', {}).get('anime', {})
        return {
            "title": anime.get("titles", {}).get("fr", ""),
            "poster": anime.get("poster", ""),
            "synopsis": anime.get("synopsis", ""),
            "genres": anime.get("genres", []),
            "status": anime.get("status", ""),
            "year": anime.get("year", ""),
            "seasons": self._parse_seasons(anime.get("seasons", []))
        }

    def _parse_seasons(self, seasons_raw):
        return [{
            "number": s.get("number", 0),
            "episodes": [{
                "num": ep.get("number", 0),
                "title": ep.get("title", ""),
                "vf": ep.get("hasVf", False),
                "vo": ep.get("hasVostfr", False)
            } for ep in s.get("episodes", [])]
        } for s in seasons_raw]

    def get_episode_sources(self, slug, season, episode, lang):
        url = f"{self.base_url}/anime/{slug}/saison-{season}/episode-{episode}?lang={lang}"
        page = self.fetcher.fetch(url)
        if page.status != 200: return []

        # Sources are usually in the page props or embedded in the HTML
        # If the site uses iframes, they are easy to find
        sources = []
        iframes = page.css("iframe::attr(src)").getall()
        for src in iframes:
            if "vidmoly" in src: sources.append({"name": "VIDMOLY", "url": src})
            elif "sibnet" in src: sources.append({"name": "SIBNET", "url": src})
            elif "sendvid" in src: sources.append({"name": "SENDVID", "url": src})

        return sources

class Resolver:
    @staticmethod
    def resolve_vidmoly(embed_url):
        import requests
        r = requests.get(embed_url)
        m3u8 = re.search(r'file:\s*"(.*?\.m3u8)"', r.text)
        if m3u8:
            return {"url": m3u8.group(1), "qualities": ["480p", "720p", "1080p"]}
        return None

    @staticmethod
    def resolve_sibnet(embed_url):
        import requests
        headers = {"Referer": "https://video.sibnet.ru/"}
        r = requests.get(embed_url, headers=headers)
        match = re.search(r'src:\s*"(.*?\.mp4)"', r.text)
        if match:
            video_url = "https://video.sibnet.ru" + match.group(1)
            r_final = requests.head(video_url, headers=headers, allow_redirects=True)
            return {"url": r_final.url}
        return None

    @staticmethod
    def resolve_sendvid(embed_url):
        import requests
        r = requests.get(embed_url)
        match = re.search(r'source\s*src="(.*?\.mp4)"', r.text)
        if match:
            return {"url": match.group(1)}
        return None
