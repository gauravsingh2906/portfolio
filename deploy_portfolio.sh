#!/bin/bash

# 1️⃣ Build Kobweb portfolio
cd /d/kobweb/PortfolioKobweb
echo "Building Kobweb site..."
./gradlew kobwebExport

# 2️⃣ Remove old portfolio folder in GitHub Pages repo
cd /d/github/gauravsingh2906.github.io
rm -rf portfolio
mkdir portfolio

# 3️⃣ Copy exported site to GitHub Pages repo
cp -r /d/kobweb/PortfolioKobweb/site/.kobweb/site/system/* portfolio/

# 4️⃣ Commit & push changes
git add portfolio
git commit -m "Deploy updated portfolio site"
git push origin master

echo "✅ Deployment complete! Visit https://gauravsingh2906.github.io/portfolio/"
