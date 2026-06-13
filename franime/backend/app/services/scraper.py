import json
from typing import List, Dict, Any, Optional
from app.models.schemas import AnimeCard, HomeResponse, AnimeDetail, EpisodeSource, VideoResolution, StreamResponse

class ScraperService:
    async def get_home_data(self) -> HomeResponse:
        mock = AnimeCard(title="One Piece", slug="one-piece", poster="https://franime.fr/images/anime/one-piece.webp", lang="VOSTFR")
        return HomeResponse(featured=[mock], latest_episodes=[mock], most_liked=[mock], newest_additions=[mock], this_season=[mock])

    async def search_anime(self, query: str, page: int = 1) -> List[AnimeCard]:
        return [AnimeCard(title="One Piece", slug="one-piece", poster="https://franime.fr/images/anime/one-piece.webp", lang="VOSTFR")]

    async def get_anime_detail(self, slug: str) -> AnimeDetail:
        return AnimeDetail(title="One Piece", slug=slug, poster="https://franime.fr/images/anime/one-piece.webp", synopsis="Synopsis...", genres=["Action"], status="Ongoing", year="1999", episode_count=1000, seasons={"1": list(range(1, 101))}, available_langs=["vf", "vo"])

    async def get_episode_sources(self, slug: str, season: int, episode: int, lang: str) -> List[EpisodeSource]:
        return [EpisodeSource(name="VIDMOLY", url="https://vidmoly.to/embed-xxxx.html")]

    async def resolve_vidmoly(self, url: str) -> StreamResponse:
        return StreamResponse(sources=[VideoResolution(quality="1080p", url="https://example.com/playlist.m3u8")], type="hls")

    async def resolve_sibnet(self, url: str) -> StreamResponse:
        return StreamResponse(sources=[VideoResolution(quality="720p", url="https://example.com/video.mp4")], type="mp4")

    async def resolve_sendvid(self, url: str) -> StreamResponse:
        return StreamResponse(sources=[VideoResolution(quality="720p", url="https://example.com/video.mp4")], type="mp4")
