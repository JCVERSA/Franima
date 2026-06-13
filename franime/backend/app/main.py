from fastapi import FastAPI, Query, HTTPException, Depends
from typing import List, Optional
from app.models.schemas import HomeResponse, AnimeCard, AnimeDetail, EpisodeSource, StreamResponse
from app.services.scraper import ScraperService
from cachetools import TTLCache

app = FastAPI(title="FrAnime API")
scraper = ScraperService()
cache = TTLCache(maxsize=100, ttl=900)

@app.get("/api/home", response_model=HomeResponse)
async def get_home():
    if "home" in cache: return cache["home"]
    data = await scraper.get_home_data()
    cache["home"] = data
    return data

@app.get("/api/search", response_model=List[AnimeCard])
async def search(q: str, page: int = 1):
    return await scraper.search_anime(q, page)

@app.get("/api/catalogue", response_model=List[AnimeCard])
async def catalogue(genre: str = "", status: str = "", ordre: str = "popularite", page: int = 1):
    return await scraper.search_anime("", page)

@app.get("/api/anime/{slug}", response_model=AnimeDetail)
async def get_anime(slug: str):
    return await scraper.get_anime_detail(slug)

@app.get("/api/episode/{slug}", response_model=List[EpisodeSource])
async def get_episode(slug: str, s: int, ep: int, lang: str):
    return await scraper.get_episode_sources(slug, s, ep, lang)

@app.get("/api/resolve/vidmoly", response_model=StreamResponse)
async def resolve_vidmoly(url: str):
    return await scraper.resolve_vidmoly(url)

@app.get("/api/resolve/sibnet", response_model=StreamResponse)
async def resolve_sibnet(url: str):
    return await scraper.resolve_sibnet(url)

@app.get("/api/resolve/sendvid", response_model=StreamResponse)
async def resolve_sendvid(url: str):
    return await scraper.resolve_sendvid(url)
