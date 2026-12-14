#!/usr/bin/env bash
# Makes the mod's icon: a Fabric client photographs the wok on a grass block from a corner
# (WokVideos.iconPhoto), then the name goes on top. Writes src/main/resources/assets/mixed_meals/icon.png.
# Opens a game window for a minute. Needs Python 3 with Pillow.
set -euo pipefail
cd "$(dirname "$0")/.."
mkdir -p videos
photo="$PWD/videos/icon-photo.png"
rm -f "$photo"
MIXED_MEALS_ICON="$photo" ./gradlew :26.3-fabric:runClientGameTest
python3 - "$photo" src/main/resources/assets/mixed_meals/icon.png <<'PY'
import sys
from PIL import Image, ImageDraw, ImageFont
photo = Image.open(sys.argv[1]).convert("RGBA")
w, h = photo.size
side = min(w, h)
icon = photo.crop(((w - side) // 2, (h - side) // 2, (w + side) // 2, (h + side) // 2)).resize((512, 512), Image.LANCZOS)
draw = ImageDraw.Draw(icon)
font = ImageFont.truetype("/System/Library/Fonts/Supplemental/Times New Roman.ttf", 92)
text = "MixedMeals"
left, top, right, bottom = draw.textbbox((0, 0), text, font=font, stroke_width=6)
draw.text(((512 - (right - left)) / 2 - left, 40 - top), text, font=font, fill="black", stroke_width=6, stroke_fill="white")
icon.save(sys.argv[2])
PY
echo "src/main/resources/assets/mixed_meals/icon.png"
