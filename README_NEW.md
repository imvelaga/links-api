# 🔗 Personal Link Hub API

> A modern Spring Boot REST API for managing your personal social media links - like Linktree but for developers! Built with Java 17, Spring Boot 3, and PostgreSQL.

## ✨ Features

- 📱 **Social Media Integration** - Predefined platforms with icons and colors
- 🎨 **Visual Customization** - Font Awesome icons, custom colors, display ordering
- 📊 **Analytics** - Click tracking for each link
- ⭐ **Featured Links** - Highlight your most important links
- 🔧 **Management API** - Full CRUD operations with search capabilities
- 📋 **Public Profile** - Ready-to-use endpoint for displaying your links
- 🚀 **Developer-Friendly** - Clean REST API with comprehensive documentation

## 🚀 Quick Start

### Prerequisites
- Java 17+
- Maven 3.6+
- PostgreSQL 12+ (or use Docker)

### Setup & Run
```bash
# 1. Clone and build
git clone <repository-url>
cd links-api
mvn clean compile

# 2. Start PostgreSQL database
docker-compose up -d

# 3. Run application
mvn spring-boot:run

# 4. Test your personal profile
curl http://localhost:8080/api/links/profile
```

## 📋 API Endpoints

### 🌟 Public Profile Endpoints
| Method | Endpoint | Description | Example |
|--------|----------|-------------|---------|
| `GET` | `/api/links/profile` | Get all active links ordered for display | [View Profile](#profile-response) |
| `GET` | `/api/links/featured` | Get only featured links | [Featured Links](#featured-response) |
| `GET` | `/api/links/platform/{platform}` | Get links by platform (FACEBOOK, INSTAGRAM, etc.) | [Platform Links](#platform-response) |
| `POST` | `/api/links/{id}/click` | Track a link click (increments counter) | 204 No Content |

### ⚙️ Management Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/links` | Get all links (with optional `?includeInactive=true`) |
| `GET` | `/api/links/{id}` | Get specific link details |
| `POST` | `/api/links` | Create new link |
| `PUT` | `/api/links/{id}` | Update existing link |
| `DELETE` | `/api/links/{id}` | Soft delete link (sets `isActive=false`) |
| `PUT` | `/api/links/{id}/featured` | Toggle featured status |
| `PUT` | `/api/links/reorder` | Reorder links by display order |
| `GET` | `/api/links/search/title?query={keyword}` | Search by title |
| `GET` | `/api/links/search/description?query={keyword}` | Search by description |
| `GET` | `/api/links/count` | Get count of active links |

## 📱 Supported Social Platforms

The API includes predefined social media platforms with appropriate icons and brand colors:

| Platform | Icon | Color | Platform | Icon | Color |
|----------|------|-------|----------|------|-------|
| Facebook | `fab fa-facebook` | #1877F2 | Instagram | `fab fa-instagram` | #E4405F |
| Twitter/X | `fab fa-twitter` | #1DA1F2 | LinkedIn | `fab fa-linkedin` | #0A66C2 |
| GitHub | `fab fa-github` | #181717 | YouTube | `fab fa-youtube` | #FF0000 |
| TikTok | `fab fa-tiktok` | #000000 | Spotify | `fab fa-spotify` | #1DB954 |
| Discord | `fab fa-discord` | #5865F2 | Twitch | `fab fa-twitch` | #9146FF |
| WhatsApp | `fab fa-whatsapp` | #25D366 | Telegram | `fab fa-telegram` | #0088CC |
| Snapchat | `fab fa-snapchat` | #FFFC00 | Pinterest | `fab fa-pinterest` | #E60023 |

Plus Website, Email, Phone, and 10+ more platforms!

## 🏗️ Link Entity Structure

```json
{
  "id": 1,
  "title": "My Instagram",
  "url": "https://instagram.com/johndoe",
  "description": "Check out my photos and stories",
  "platform": "INSTAGRAM",
  "icon": "fab fa-instagram",
  "displayOrder": 1,
  "color": "#E4405F",
  "isFeatured": true,
  "clickCount": 78,
  "createdAt": "2025-10-02T10:30:00",
  "updatedAt": "2025-10-02T10:30:00",
  "isActive": true
}
```

## 📝 API Usage Examples

### <a id="profile-response"></a>Get Your Public Profile

```bash
curl http://localhost:8080/api/links/profile
```

**Response:**
```json
[
  {
    "id": 1,
    "title": "My Facebook",
    "url": "https://facebook.com/johndoe",
    "description": "Follow me on Facebook for updates",
    "platform": "FACEBOOK",
    "icon": "fab fa-facebook",
    "displayOrder": 0,
    "color": "#1877F2",
    "isFeatured": true,
    "clickCount": 45,
    "isActive": true
  },
  {
    "id": 2,
    "title": "Instagram Profile",
    "url": "https://instagram.com/johndoe",
    "description": "Check out my photos and stories",
    "platform": "INSTAGRAM",
    "icon": "fab fa-instagram",
    "displayOrder": 1,
    "color": "#E4405F",
    "isFeatured": true,
    "clickCount": 78,
    "isActive": true
  }
]
```

### Create a New Social Link

```bash
curl -X POST http://localhost:8080/api/links \
  -H "Content-Type: application/json" \
  -d '{
    "title": "My LinkedIn",
    "url": "https://linkedin.com/in/johndoe",
    "description": "Connect with me professionally",
    "platform": "LINKEDIN",
    "icon": "fab fa-linkedin",
    "displayOrder": 3,
    "color": "#0A66C2",
    "isFeatured": false
  }'
```

### <a id="featured-response"></a>Get Featured Links Only

```bash
curl http://localhost:8080/api/links/featured
```

### <a id="platform-response"></a>Get Links by Platform

```bash
curl http://localhost:8080/api/links/platform/INSTAGRAM
```

### Track a Link Click

```bash
curl -X POST http://localhost:8080/api/links/1/click
```

### Reorder Your Links

```bash
curl -X PUT http://localhost:8080/api/links/reorder \
  -H "Content-Type: application/json" \
  -d '[1, 3, 2, 4, 5]'
```

## 🛠️ Database Setup

### Option 1: Docker (Recommended)

```bash
docker-compose up -d
```

The included `docker-compose.yml` sets up PostgreSQL with the `links` schema.

### Option 2: Manual PostgreSQL Setup

```sql
-- Connect to PostgreSQL and run:
CREATE SCHEMA IF NOT EXISTS links;
```

Update `application.properties` if needed:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/postgres?currentSchema=links
spring.datasource.username=postgres
spring.datasource.password=postgres
```

## 🎨 Frontend Integration

This API is designed to power a personal link hub website. Here's how to integrate:

### Display User Profile
```javascript
// Fetch and display all links
fetch('http://localhost:8080/api/links/profile')
  .then(response => response.json())
  .then(links => {
    links.forEach(link => {
      // Create link button with platform styling
      const button = document.createElement('a');
      button.href = link.url;
      button.innerHTML = `<i class="${link.icon}"></i> ${link.title}`;
      button.style.backgroundColor = link.color;
      button.onclick = () => trackClick(link.id);
      
      document.getElementById('links-container').appendChild(button);
    });
  });

// Track clicks for analytics
function trackClick(linkId) {
  fetch(`http://localhost:8080/api/links/${linkId}/click`, { method: 'POST' });
}
```

### Featured Links Section
```javascript
// Show only featured links in hero section
fetch('http://localhost:8080/api/links/featured')
  .then(response => response.json())
  .then(featured => {
    // Display featured links prominently
  });
```

## 🔧 Development

### Running Tests
```bash
mvn test
```

### Building for Production
```bash
mvn clean package
java -jar target/links-api-0.0.1-SNAPSHOT.jar
```

### Sample Data

The application includes sample social media links data (`data.sql`):
- Facebook, Instagram, Twitter profiles
- LinkedIn and GitHub for professional links
- YouTube, TikTok for content creation
- Personal website and email contact
- Discord and Twitch for gaming/streaming

## 🏗️ Project Structure

```
src/
├── main/java/com/example/linksapi/
│   ├── LinksApiApplication.java         # Spring Boot main class
│   ├── controller/LinkController.java   # REST API endpoints
│   ├── entity/
│   │   ├── Link.java                    # Enhanced link entity
│   │   └── SocialPlatform.java          # Platform definitions enum  
│   ├── repository/LinkRepository.java   # Data access layer
│   └── service/LinkService.java         # Business logic
├── resources/
│   ├── application.properties           # PostgreSQL configuration
│   └── data.sql                         # Sample social media data
└── test/java/                           # Unit tests
```

## 🚀 Technologies

- **Java 17** - Latest LTS version
- **Spring Boot 3.2.0** - Modern framework with Jakarta EE
- **Spring Data JPA** - Database abstraction
- **PostgreSQL 42.7.2** - Production database (CVE-free)
- **H2 Database** - Testing support
- **Bean Validation** - Input validation
- **Maven** - Build and dependency management
- **Docker Compose** - Database containerization

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

**Ready to create your personal link hub? Start the application and visit `http://localhost:8080/api/links/profile` to see your social media links!** 🚀