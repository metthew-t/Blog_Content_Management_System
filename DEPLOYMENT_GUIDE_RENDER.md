# Deployment Guide for Render

This guide explains how to deploy your Blog CMS to [Render](https://render.com).

## Prerequisites
- A Render account.
- Your project uploaded to a GitHub or GitLab repository.

## Deployment Steps

1. **Connect Repository**: In the Render Dashboard, click **New** > **Blueprint**.
2. **Select Repo**: Connect your GitHub/GitLab account and select the repository containing this project.
3. **Approve Blueprint**: Render will automatically detect the `render.yaml` file. It will show you the plan to create:
   - A **Web Service** named `blog-cms`.
   - A **Persistent Disk** named `blog-data` (1GB).
4. **Deploy**: Click **Apply**.
5. **Wait for Build**: Render will build the Docker image (this takes a few minutes) and then deploy it.

## Configuration Details

The application is configured via environment variables defined in `render.yaml`:

| Variable | Value | Description |
| :--- | :--- | :--- |
| `DB_URL` | `jdbc:h2:/etc/blog_cms/data/blogdb...` | Points to the persistent disk. |
| `DB_USER` | `sa` | Default H2 user. |
| `DB_PASSWORD` | (empty) | Default H2 password. |

## Persistence Note

The database file is stored on a **Persistent Disk**. This means your blog posts and user accounts will survive application restarts and redeploys. The disk is mounted at `/etc/blog_cms/data`.

## Standard Access
Once deployed, your application will be available at a URL like `https://blog-cms-xxxx.onrender.com/`.

- **Landing Page**: `https://<your-app-url>/landing.html`
- **Admin Login**: Use `admin` / `admin` (or the credentials you've set).
