URL Shortener REST API

What it does

Generate a short code for a Url making it easy to access it from 6 characters code instead of the long original Url

Tech Stack

JDK 21+
Spring Boot frame work
PostgreSQL

Prerequisites

• Java 21+
• PostgreSQL
• Maven


How to run locally

1. Clone the repository
2. Create a PostgreSQL database called urlshortener
3. Update application.properties with your database password
4. Run UrlShortenerApplication.java in IntelliJ
5. API will be available at http://localhost:8080


Endpoints

POST /api/shorten - Shortens a URL
GET /{shortCode} - Redirects to original URL
GET /api/stats/{shortCode} - Returns URL stats
DELETE /api/url/{shortCode} - Deletes a URL

Request body:
{
“url”: “https://www.example.com/very-long-url”
}
