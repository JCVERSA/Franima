from pydantic import BaseModel
from typing import List, Optional, Dict

class AnimeCard(BaseModel):
    title: str
    slug: str
    poster: str
    lang: Optional[str] = None
    episode_num: Optional[str] = None

class HomeResponse(BaseModel):
    featured: List[AnimeCard]
    latest_episodes: List[AnimeCard]
    most_liked: List[AnimeCard]
    newest_additions: List[AnimeCard]
    this_season: List[AnimeCard]

class AnimeDetail(BaseModel):
    title: str
    original_title: Optional[str] = None
    slug: str
    poster: str
    synopsis: str
    genres: List[str]
    status: str
    year: str
    episode_count: int
    seasons: Dict[str, List[int]]
    available_langs: List[str]

class EpisodeSource(BaseModel):
    name: str
    url: str
    quality: Optional[str] = None

class VideoResolution(BaseModel):
    quality: str
    url: str

class StreamResponse(BaseModel):
    sources: List[VideoResolution]
    type: str
