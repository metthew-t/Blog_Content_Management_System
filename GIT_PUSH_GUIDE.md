# Step-by-Step Guide: Pushing Code to GitHub

This guide will walk you through the process of putting your code onto GitHub so it can be deployed to Render.

## 1. Create a Repository on GitHub
1. Log in to [GitHub](https://github.com).
2. Click the **+** icon in the top right and select **New repository**.
3. Give it a name (e.g., `matty-blog-cms`).
4. Keep it **Public** (or Private if you prefer).
5. **DO NOT** initialize with a README, license, or .gitignore (we already have these).
6. Click **Create repository**.
7. Keep the "Quick setup" page open; we will need the URL (e.g., `https://github.com/your-username/matty-blog-cms.git`).

## 2. Initialize Git Locally
Open your terminal in the project folder and run these commands:

```bash
# 1. Initialize the local folder as a Git repository
git init

# 2. Add all files to the "staging area"
git add .

# 3. Create your first commit
git commit -m "Initial commit for Render deployment"

# 4. Rename the main branch to 'main'
git branch -M main
```

## 3. Connect Local Repo to GitHub
Copy the link from your GitHub repository page and run:

```bash
# Replace <GITHUB_REPO_URL> with your actual repository URL
git remote add origin <GITHUB_REPO_URL>
```

## 4. Push to GitHub
Finally, upload your code:

```bash
git push -u origin main
```

> [!IMPORTANT]
> If this is your first time pushing, a window might pop up asking you to log in to GitHub to authorize the upload.

## Summary of Commands
```bash
git init
git add .
git commit -m "Initial commit"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO.git
git push -u origin main
```
