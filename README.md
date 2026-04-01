# CodeArena - LeetCode Clone

A full-stack coding challenge platform built with Spring Boot 3, React 18, and modern DevOps practices. Master coding interviews with real-time code execution, AI-powered explanations, and community features.

## 🎯 Features

- **20+ Curated Problems** - Easy, Medium, and Hard difficulty levels
- **Multi-Language Support** - Python, JavaScript, C++, Java
- **Real-Time Code Execution** - Run and submit code instantly via Piston API
- **AI Explanations** - Get Claude-powered hints and approaches (Premium)
- **JWT Authentication** - Secure stateless authentication with refresh tokens
- **User Profiles** - Track solved problems and progress
- **Admin Dashboard** - Create problems, manage users, control subscriptions
- **Dark Theme** - Beautiful, eye-friendly dark UI with Tailwind CSS
- **Responsive Design** - Works seamlessly on desktop and mobile

## 🏗️ Tech Stack

| Component | Technology |
|-----------|-----------|
| **Backend** | Spring Boot 3.2 (Java 17) |
| **Frontend** | React 18 + Vite |
| **Database** | H2 (dev) / PostgreSQL (prod) |
| **Code Editor** | Monaco Editor |
| **Code Execution** | Piston API |
| **AI** | Anthropic Claude API |
| **Styling** | Tailwind CSS |
| **Auth** | JWT (HS256) |

## 📋 Prerequisites

- **Java 17+** - Download from [oracle.com](https://www.oracle.com/java/technologies/downloads/)
- **Node.js 18+** - Download from [nodejs.org](https://nodejs.org/)
- **Maven 3.8+** - Included with most Java IDEs
- **npm or yarn** - Comes with Node.js
- **ANTHROPIC_API_KEY** - Get from [Anthropic Console](https://console.anthropic.com/)

## 🚀 Local Setup

### 1. Clone and Navigate

```bash
cd "D:\Intuit Project\codearena"
```

### 2. Set Environment Variables

**Windows PowerShell:**
```powershell
$env:ANTHROPIC_API_KEY="sk-ant-..." # Your Anthropic API key
```

**Windows CMD:**
```cmd
set ANTHROPIC_API_KEY=sk-ant-...
```

**Linux/macOS:**
```bash
export ANTHROPIC_API_KEY="sk-ant-..."
```

### 3. Start Backend Server

```bash
cd backend
mvn spring-boot:run
```

Backend runs at: **http://localhost:8080**

H2 Console available at: **http://localhost:8080/h2-console**
- JDBC URL: `jdbc:h2:mem:codearena`
- Username: `sa`
- Password: (leave empty)

### 4. Start Frontend Development Server

In a new terminal:

```bash
cd frontend
npm install
npm run dev
```

Frontend runs at: **http://localhost:5173**

## 🔐 Default Login Credentials

| Role | Username | Email | Password |
|------|----------|-------|----------|
| Admin | admin | admin@codearena.com | Admin@1234 |
| Premium | paid_user | paid@codearena.com | Paid@1234 |
| Free | free_user | free@codearena.com | Free@1234 |

> **Note:** All passwords are hashed with BCrypt. Use the credentials above to log in.

## 📁 Project Structure

```
codearena/
├── backend/                              # Spring Boot Application
│   ├── src/main/java/com/codearena/
│   │   ├── controller/                   # REST endpoints
│   │   ├── service/                      # Business logic
│   │   ├── model/                        # JPA entities
│   │   ├── repository/                   # Data access
│   │   ├── security/                     # JWT & Auth
│   │   ├── dto/                          # Request/Response DTOs
│   │   ├── exception/                    # Error handling
│   │   ├── config/                       # Spring configuration
│   │   ├── util/                         # Utilities (Piston client)
│   │   └── CodeArenaApplication.java     # Main entry point
│   ├── src/main/resources/
│   │   ├── application.properties        # H2 config (dev)
│   │   ├── application-prod.properties   # PostgreSQL (prod)
│   │   └── data.sql                      # Seed data (20 problems)
│   └── pom.xml                           # Maven dependencies
│
├── frontend/                             # React + Vite Application
│   ├── src/
│   │   ├── pages/                        # Page components
│   │   ├── components/                   # Reusable components
│   │   ├── context/                      # AuthContext for state
│   │   ├── api/                          # Axios instance
│   │   ├── utils/                        # Helpers & constants
│   │   ├── App.jsx                       # Main router
│   │   ├── main.jsx                      # Entry point
│   │   └── index.css                     # Global styles
│   ├── public/                           # Static assets
│   ├── package.json                      # NPM dependencies
│   ├── vite.config.js                    # Vite config
│   ├── tailwind.config.js                # Tailwind theme
│   └── index.html                        # HTML template
│
└── README.md                             # This file
```

## 🔌 API Endpoints Reference

### Authentication
- `POST /api/auth/signup` - Register new user
- `POST /api/auth/login` - Login user
- `POST /api/auth/refresh` - Refresh access token
- `POST /api/auth/logout` - Logout

### Problems
- `GET /api/problems` - List all problems (paginated)
- `GET /api/problems/:slug` - Get problem details
- `GET /api/problems/:slug/starter-code?language=PYTHON` - Get starter code

### Submissions
- `POST /api/submissions/run` - Run code (test execution)
- `POST /api/submissions/submit` - Submit for judging
- `GET /api/submissions/mine` - User's submission history
- `GET /api/submissions/:id` - Submission details

### User
- `GET /api/users/me` - Current user profile
- `GET /api/users/profile/:username` - Public user profile

### AI Explanations (Requires Premium)
- `POST /api/ai/explain` - Get Claude explanation for problem

### Admin (Requires ADMIN role)
- `POST /api/admin/problems` - Create problem
- `PUT /api/admin/problems/:id` - Edit problem
- `DELETE /api/admin/problems/:id` - Delete problem
- `POST /api/admin/problems/:id/testcases` - Add test case
- `DELETE /api/admin/testcases/:id` - Delete test case
- `POST /api/admin/problems/:id/starter-code` - Set starter code
- `GET /api/admin/users` - List all users
- `PUT /api/admin/users/:id/subscription` - Toggle subscription
- `PUT /api/admin/users/:id/role` - Toggle role

## 🗄️ Database

### H2 (Development - Default)

H2 is an in-memory database that automatically initializes on startup with seed data (20 problems + 3 test users).

**Advantages:**
- Zero setup required
- Automatic schema creation
- Perfect for local development and testing

### PostgreSQL (Production)

To use PostgreSQL in production:

1. **Install PostgreSQL** and create a database:
```sql
CREATE DATABASE codearena;
```

2. **Update `application.properties` or use environment variables:**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/codearena
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

3. **Run Spring Boot with prod profile:**
```bash
java -jar app.jar --spring.profiles.active=prod
```

## 🛠️ Seeded Problems

The database is pre-populated with 20 curated problems:

**Easy (8 problems):**
1. Two Sum
2. Valid Parentheses
3. Reverse String
4. Palindrome Number
5. Fibonacci Number
6. Maximum Subarray (Kadane's)
7. Climbing Stairs
8. Merge Two Sorted Lists

**Medium (8 problems):**
9. Longest Substring Without Repeating Characters
10. 3Sum
11. Container With Most Water
12. Binary Search
13. Search in Rotated Sorted Array
14. Combination Sum
15. Word Search
16. Validate Binary Search Tree

**Hard (4 problems):**
17. Median of Two Sorted Arrays
18. Trapping Rain Water
19. N-Queens
20. Word Ladder

Each problem includes:
- Full problem description (markdown)
- Constraints and examples
- 3+ test cases (1 visible, 2 hidden)
- Starter code templates (Python, JavaScript, C++, Java)

## 🔑 Key Features Explained

### JWT Authentication

- **Access Token**: 15-minute expiry, used for API requests
- **Refresh Token**: 7-day expiry, used to obtain new access tokens
- **Stateless**: No session storage required
- **Automatic Refresh**: Frontend automatically refreshes expired tokens

### Code Execution (Piston API)

- Supports Python 3.10, JavaScript 18, C++ 10, Java 15
- Runs untrusted user code in sandboxed environment
- Returns stdout, stderr, and exit code
- Test output is compared with expected output

### AI Explanations (Claude API)

- Premium feature only
- Provides problem explanation, intuition, and approach
- Recommends time/space complexity analysis
- Formatted in markdown for better readability

### Role-Based Access

| Role | Permissions |
|------|-----------|
| USER | Solve problems, view results |
| ADMIN | Create problems, manage users, toggle subscriptions |

### Subscription Tiers

| Feature | Free | Premium |
|---------|------|---------|
| Problem Access | ✅ | ✅ |
| Code Execution | ✅ | ✅ |
| AI Explanations | ❌ | ✅ |
| View Solutions | ❌ | ✅ |
| Problem Creation | ❌ | ADMIN |

## 📊 Database Schema

See `backend/src/main/java/com/codearena/model/` for all entity definitions.

## 🔒 Security

- **Passwords**: BCrypt hashing (strength 12)
- **JWT**: HS256 signing with configurable secret
- **CORS**: Configured for localhost:5173
- **Validation**: @Valid annotations on all request bodies
- **Error Handling**: Generic error messages to prevent info leakage

## 🚢 Deployment

### Backend Deployment

1. Build JAR:
```bash
cd backend
mvn clean package -DskipTests
```

2. Deploy to cloud (AWS, Google Cloud, Heroku):
```bash
java -jar target/codearena-backend-1.0.0.jar \
  --spring.profiles.active=prod \
  --spring.datasource.url=jdbc:postgresql://... \
  --spring.datasource.username=$DB_USERNAME \
  --spring.datasource.password=$DB_PASSWORD \
  --ai.anthropic.apiKey=$ANTHROPIC_API_KEY
```

### Frontend Deployment

1. Build optimized version:
```bash
cd frontend
npm run build
```

2. Deploy `dist/` folder to:
   - Vercel
   - Netlify
   - AWS S3 + CloudFront
   - Any static hosting

## 📝 Environment Variables

**Backend (Spring Boot):**
- `ANTHROPIC_API_KEY` - Claude API key for AI explanations
- `JWT_SECRET` - Secret key for JWT signing
- `DB_USERNAME` - PostgreSQL username
- `DB_PASSWORD` - PostgreSQL password

**Frontend (.env):**
- `VITE_API_URL` - Backend API URL (default: http://localhost:8080)

## 🐛 Troubleshooting

### Backend won't start

```bash
# Clear Maven cache
mvn clean install -DskipTests

# Check Java version
java -version  # Should be 17+

# Check if port 8080 is free
# If not, change in application.properties: server.port=8081
```

### Frontend build errors

```bash
# Clear node_modules and reinstall
rm -rf node_modules package-lock.json
npm install

# Clear Vite cache
rm -rf node_modules/.vite
```

### Code execution not working

- Verify Piston API is accessible: https://emkc.org/api/v2/piston/runtimes
- Check if code language is supported
- Check stderr output for compilation errors

### AI Explanations return error

- Verify `ANTHROPIC_API_KEY` is set correctly
- Check account has credits at console.anthropic.com
- Verify user has PAID subscription

## 📚 Learning Resources

- **Spring Boot**: https://spring.io/projects/spring-boot
- **React**: https://react.dev
- **JWT**: https://jwt.io
- **Tailwind**: https://tailwindcss.com
- **Monaco Editor**: https://microsoft.github.io/monaco-editor/

## 📄 License

MIT License - Feel free to use for educational and commercial projects.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/amazing-feature`
3. Commit changes: `git commit -m 'Add amazing feature'`
4. Push to branch: `git push origin feature/amazing-feature`
5. Open a Pull Request

## 💬 Support

For issues, questions, or suggestions:
- Create an issue on GitHub
- Email: support@codearena.com
- Check existing issues for solutions

## 🎓 Educational Use

This project is perfect for:
- Learning full-stack development
- Understanding JWT authentication
- Learning Spring Boot best practices
- React and modern frontend patterns
- System design concepts

---

**Built with ❤️ by the CodeArena team**

Last Updated: March 2026

