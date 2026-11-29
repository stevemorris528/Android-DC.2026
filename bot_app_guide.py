"""
Android DC++ app guide for the hub AI bot.

Copy this file next to the bot's script on the PC that runs the bot, then in the bot:

    from bot_app_guide import build_system_prompt, guide_updated

    system_prompt = build_system_prompt(personality)   # use where the bot builds its AI instructions
    status["docs_updated"] = guide_updated()           # optional: "Last GitHub docs update" tile in the app

The guide is downloaded from GitHub, kept in memory, and refreshed every 6 hours.
If GitHub can't be reached, the last downloaded copy is used (and a copy on disk, after a restart).
"""
import os
import time
import urllib.request

# Raw link to the guide on GitHub (plain text, readable by the bot).
GUIDE_URL = "https://raw.githubusercontent.com/stevemorris528/Android-DC.2026/master/APP_GUIDE.md"
# Human-readable page, given to users when the guide doesn't cover their question.
GUIDE_PAGE = "https://github.com/stevemorris528/Android-DC.2026/blob/master/APP_GUIDE.md"
PROJECT_PAGE = "https://github.com/stevemorris528/Android-DC.2026"
# Download link for the app (APK). Always give this one when someone asks where to download the app.
DOWNLOAD_LINK = "https://tinyurl.com/489d5c2v"

REFRESH_SECONDS = 6 * 3600  # re-download every 6 hours
CACHE_FILE = os.path.join(os.path.dirname(os.path.abspath(__file__)), "APP_GUIDE.cache.md")

_guide = {"text": "", "fetched": 0.0, "updated": ""}


def _load_cache():
    try:
        with open(CACHE_FILE, "r", encoding="utf-8") as f:
            _guide["text"] = f.read()
        _guide["updated"] = time.strftime("%Y-%m-%d %H:%M", time.localtime(os.path.getmtime(CACHE_FILE)))
    except OSError:
        pass


def get_app_guide(force=False):
    """Returns the app guide text, downloading it again when the copy is older than REFRESH_SECONDS."""
    if not _guide["text"]:
        _load_cache()
    if force or not _guide["fetched"] or time.time() - _guide["fetched"] > REFRESH_SECONDS:
        try:
            req = urllib.request.Request(GUIDE_URL, headers={"User-Agent": "hub-ai-bot"})
            with urllib.request.urlopen(req, timeout=15) as r:
                text = r.read().decode("utf-8")
            if text.strip():
                _guide["text"] = text
                _guide["updated"] = time.strftime("%Y-%m-%d %H:%M")
                try:
                    with open(CACHE_FILE, "w", encoding="utf-8") as f:
                        f.write(text)
                except OSError:
                    pass
        except Exception as e:  # keep the old copy
            print("App guide download failed:", e)
        _guide["fetched"] = time.time()
    return _guide["text"]


def guide_updated():
    """When the guide was last downloaded, e.g. '2026-11-30 09:15' ('' if never)."""
    get_app_guide()
    return _guide["updated"]


def build_system_prompt(personality):
    """The bot's personality plus the app guide, for questions about the Android DC++ app."""
    guide = get_app_guide()
    rules = (
        "\n\nUsers may ask about the Android DC++ app. Answer those questions ONLY from the guide below. "
        "Give short step-by-step answers that use the app's own tab and button names "
        "(e.g. 'Hubs tab > tap the hub > Edit Nick & Password'). "
        "If the guide does not cover it, say so and point to " + GUIDE_PAGE + " or " + PROJECT_PAGE + ". "
        "When someone asks where the guide is, give them " + GUIDE_PAGE + ". "
        "When someone asks for a download link or where to get the app or APK, give ONLY " + DOWNLOAD_LINK + "."
    )
    if not guide:
        return personality + rules + "\n\n(The app guide could not be loaded right now.)"
    return personality + rules + "\n\n=== ANDROID DC++ APP GUIDE ===\n" + guide


if __name__ == "__main__":
    # Quick test: python bot_app_guide.py
    text = get_app_guide(force=True)
    print("Downloaded", len(text), "characters, updated", guide_updated())
    print(text[:300])
