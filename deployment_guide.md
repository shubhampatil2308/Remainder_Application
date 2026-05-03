# Remainder Application - Deployment Guide

This guide will help you deploy your Remainder Application to **Render**, which offers a free tier for web services and databases.

## Step 1: Push Your Code to GitHub
Ensure all your changes (including the new `Dockerfile`) are pushed to a GitHub repository.

## Step 2: Set Up a Database
You need a MySQL database. You can use Render's managed PostgreSQL (and adapt the code) or a free MySQL provider like **Aiven** or **Railway**.

### Using Aiven (Free MySQL):
1. Create a free account at [aiven.io](https://aiven.io/).
2. Create a new **MySQL** service (choose the free tier).
3. Once active, copy the **Connection URI**, **Username**, and **Password**.

## Step 3: Deploy on Render
1. Create a free account at [render.com](https://render.com/).
2. Click **New +** > **Web Service**.
3. Connect your GitHub repository.
4. Configure the service:
   - **Name**: `remainder-app`
   - **Environment**: `Docker` (Render will automatically detect the `Dockerfile`)
   - **Plan**: `Free`
5. Click **Advanced** to add **Environment Variables**:

| Key | Value |
| :--- | :--- |
| `DB_URL` | `jdbc:mysql://<hostname>:<port>/<database_name>` |
| `DB_USERNAME` | `<your_db_username>` |
| `DB_PASSWORD` | `<your_db_password>` |
| `JWT_SECRET` | `A-Long-Random-Secret-Key-For-Security-123456` |
| `MAIL_USERNAME` | `your-email@gmail.com` |
| `MAIL_PASSWORD` | `your-google-app-password` |
| `PORT` | `8080` |

6. Click **Create Web Service**.

## Step 4: Access Your App
Once the build is complete, Render will provide a URL like `https://remainder-app.onrender.com`.

---

### Alternative: Local Deployment with Docker
If you just want to run the containerized app locally:
1. Build the image:
   ```bash
   docker build -t remainder-app .
   ```
2. Run the container:
   ```bash
   docker run -p 8080:8080 \
     -e DB_URL=jdbc:mysql://host.docker.internal:3306/reminder_db \
     -e DB_USERNAME=root \
     -e DB_PASSWORD=root \
     remainder-app
   ```
