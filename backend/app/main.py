from fastapi import FastAPI, Query, HTTPException
from typing import Optional, List
import json
import time
from pydantic import BaseModel
from .scraper import FrAnimeScraper, Resolver

app = FastAPI(title="FrAnime Backend API")
scraper = FrAnimeScraper()
resolver = Resolver()

# Simple in-memory cache
cache = {}
CACHE_TTL = 900 # 15 minutes

def get_from_cache(key):
    if key in cache:
        item, timestamp = cache[key]
        if time.time() - timestamp < CACHE_TTL:
            return item
    return None

def set_to_cache(key, value):
    cache[key] = (value, time.time())

@app.get("/api/home")
async def get_home():
    cached = get_from_cache("home")
    if cached:
        return cached

    data = scraper.get_home()
    if not data:
        # Fallback to empty structure instead of error for better app stability
        data = {"featured":[], "last_episodes":[], "most_liked":[], "last_added":[], "this_season":[]}

    set_to_cache("home", data)
    return data

@app.get("/api/search")
async def search(q: str, page: int = 1):
    results = scraper.search(q, page)
    return {"results": results, "page": page}

@app.get("/api/catalogue")
async def catalogue(genre: str = "", status: str = "", ordre: str = "", page: int = 1):
    # This would need a specialized scraper method
    return {"results": [], "page": page}

@app.get("/api/anime/{slug}")
async def get_anime(slug: str):
    cached = get_from_cache(f"anime_{slug}")
    if cached:
        return cached

    data = scraper.get_anime_detail(slug)
    if not data:
        raise HTTPException(status_code=404, detail="Anime not found")

    set_to_cache(f"anime_{slug}", data)
    return data

@app.get("/api/episode/{slug}")
async def get_episode(slug: str, s: int, ep: int, lang: str):
    sources = scraper.get_episode_sources(slug, s, ep, lang)
    return {"sources": sources}

@app.get("/api/resolve/vidmoly")
async def resolve_vidmoly(url: str):
    res = resolver.resolve_vidmoly(url)
    if not res: raise HTTPException(status_code=400, detail="Could not resolve Vidmoly")
    return res

@app.get("/api/resolve/sibnet")
async def resolve_sibnet(url: str):
    res = resolver.resolve_sibnet(url)
    if not res: raise HTTPException(status_code=400, detail="Could not resolve Sibnet")
    return res

@app.get("/api/resolve/sendvid")
async def resolve_sendvid(url: str):
    res = resolver.resolve_sendvid(url)
    if not res: raise HTTPException(status_code=400, detail="Could not resolve Sendvid")
    return res
