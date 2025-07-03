# Qube Spring - AI-Powered Java Enterprise Riddles Platform

## Project Overview

Qube Spring is an educational riddles platform built with Spring Boot that uses OpenAI's API to generate interactive riddles about enterprise Java technologies. 

## Business Value

**Educational Tool**: Transforms complex enterprise Java concepts into accessible, interactive learning experiences for non-technical sales professionals.

**Knowledge Transfer**: Enables sales teams to better understand and communicate the value of Java enterprise technologies including:
- Java SE, Jakarta EE, and Spring Framework fundamentals
- Application deployment and infrastructure concepts
- Performance optimization and security best practices
- Modern Java technologies and future-proofing strategies

**Customer Engagement**: Provides an interactive demonstration of how modern Spring Boot applications can integrate with AI services while maintaining enterprise-grade architecture.

## Technical Architecture

### System Architecture

```mermaid
graph TB
    A[Web Frontend] --> B[Spring Boot Application]
    B --> C[REST API Controllers]
    C --> D[RiddlesManager Service]
    D --> E[OpenAI API]
    D --> F[In-Memory Cache]
    B --> G[Static Resources]
    B --> H[Spring Actuator]
    
    subgraph "Frontend Layer"
        A
        G
    end
    
    subgraph "Application Layer"
        B
        C
        I[HomeController]
        J[RiddleController]
    end
    
    subgraph "Service Layer"
        D
        K[RiddlesUtil]
        L[Scheduled Tasks]
    end
    
    subgraph "External Services"
        E
    end
    
    subgraph "Data Layer"
        F
    end
```

### Technology Stack

- **Framework**: Spring Boot 3.5.4-SNAPSHOT
- **Java Version**: Java 21
- **Web Layer**: Spring MVC with RESTful APIs
- **HTTP Client**: Spring RestTemplate
- **Caching**: ConcurrentHashMap for in-memory caching
- **Scheduling**: Spring @Scheduled for cache cleanup
- **Validation**: Jakarta Validation with Spring Validation
- **Monitoring**: Spring Boot Actuator
- **AI Integration**: OpenAI GPT-4.1 API
- **Build Tool**: Maven
- **Testing**: JUnit 5, Spring Boot Test

## Module Architecture

### Backend Components

#### Controllers (`fish.payara.qube`)
- **HomeController**: Serves the main landing page at `/index`
- **RiddleController**: REST API endpoints for riddle operations
  - `GET /riddles/{userId}`: Fetches riddles for a specific user
  - `POST /riddles/submit`: Handles answer submissions (placeholder implementation)

#### Services
- **RiddlesManager**: Core service managing riddle generation and caching
  - Integrates with OpenAI API for dynamic riddle generation
  - Implements user-specific caching with 15-minute TTL
  - Scheduled cache cleanup every 5 minutes
  - Multiple prompt templates for varied riddle topics

#### Utilities
- **RiddlesUtil**: Utility class for JSON processing and AI request management
  - 9 different system message templates covering various Java enterprise topics
  - JSON serialization/deserialization helpers
  - RestTemplate and WebClient configuration

#### Data Models
- **Riddle**: Core riddle structure with id, hints, question, and answer
- **RiddleResponse**: API response wrapper for riddle collections
- **UserAnswerSubmissionRequest/Response**: Models for answer submission workflow
- **AiRiddleRequest**: OpenAI API request structure

### Frontend Components

#### Web Interface
- **Landing Page** (`index.html`): Payara Qube branding with Spring Boot integration showcase
- **Riddles Game** (`riddles.html`): Interactive riddle-solving interface with progress tracking
- **JavaScript Game Engine** (`main.js`): Client-side game logic with API integration

### AI Integration Architecture

```mermaid
sequenceDiagram
    participant U as User/Frontend
    participant RC as RiddleController
    participant RM as RiddlesManager
    participant RU as RiddlesUtil
    participant OAI as OpenAI API
    participant C as Cache

    U->>RC: GET /riddles/{userId}
    RC->>RM: fetchRiddles(userId)
    RM->>C: Check cache for user
    
    alt Cache Hit
        C-->>RM: Return cached riddles
        RM-->>RC: Return RiddleResponse
    else Cache Miss
        RM->>RU: generateRequestBody()
        RU-->>RM: AI request JSON
        RM->>OAI: POST request with random system prompt
        OAI-->>RM: Generated riddles JSON
        RM->>RU: processResponse(jsonResponse)
        RU-->>RM: List<Riddle>
        RM->>C: Store in cache with timestamp
        RM-->>RC: Return RiddleResponse
    end
    
    RC-->>U: Return riddles JSON
```

## API Documentation

### Riddles API

#### Get Riddles
```http
GET /riddles/{userId}
Content-Type: application/json
```

**Response Structure:**
```json
{
  "riddles": [
    {
      "id": "riddle-1",
      "hints": ["First hint", "Second hint", "Third hint"],
      "question": "The actual riddle question",
      "answer": "The answer to the riddle"
    }
  ]
}
```

#### Submit Answer (Placeholder)
```http
POST /riddles/submit
Content-Type: application/json

{
  "userId": "user123",
  "riddleId": "riddle-1",
  "answer": "user answer"
}
```

## Setup Instructions

### Prerequisites
- Java 21 or higher
- Maven 3.6+
- OpenAI API key

### Configuration
1. Clone the repository
2. Configure OpenAI API key in `application.properties`:
   ```properties
   OPEN_API_KEY=your_openai_api_key_here
   api.url=https://api.openai.com/v1/chat/completions
   ```

### Running the Application

#### Development Mode
```bash
mvn spring-boot:run
```

#### Building for Production
```bash
mvn clean package
java -jar target/qube-spring.jar
```

### Testing
```bash
mvn test
```

## Deployment

### Docker Deployment
The application is designed to be containerized and deployed on Payara Qube platform, showcasing:
- Zero Kubernetes setup requirements
- Complete data sovereignty
- Integrated monitoring capabilities
- Seamless Spring Boot deployment

### Environment Variables
- `OPEN_API_KEY`: OpenAI API authentication key
- `api.url`: OpenAI API endpoint (optional, defaults to OpenAI's completion endpoint)

## Performance Features

### Caching Strategy
- **User-specific caching**: Each user gets their own riddle set cached for 15 minutes
- **Automatic cleanup**: Scheduled task removes expired cache entries every 5 minutes
- **Memory efficient**: Uses ConcurrentHashMap for thread-safe operations

### AI Prompt Diversity
- **9 different system prompts** covering various enterprise Java topics:
  - Basic Java enterprise technologies
  - Deployment and infrastructure
  - Performance optimization
  - Security and compliance
  - Integration patterns
  - Development lifecycle
  - Economic aspects and licensing
  - Emerging technologies

## Educational Content Areas

The riddle system covers comprehensive enterprise Java education topics:

1. **Core Technologies**: Java SE, Jakarta EE, Spring Framework fundamentals
2. **Infrastructure**: Docker, Kubernetes, cloud deployment strategies
3. **Performance**: JVM tuning, caching, scalability patterns
4. **Security**: Authentication, authorization, compliance frameworks
5. **Integration**: REST APIs, messaging, database connectivity
6. **DevOps**: CI/CD, testing strategies, deployment practices
7. **Business**: Licensing models, TCO, competitive positioning
8. **Innovation**: Modern Java features, cloud-native patterns

## Future Enhancements

- **Answer Validation**: Complete the answer submission workflow with scoring
- **User Persistence**: Add database storage for user progress and statistics
- **Advanced Analytics**: Track learning progress and identify knowledge gaps
- **Multiplayer Mode**: Enable team-based riddle competitions
- **Custom Prompt Templates**: Allow administrators to create custom riddle categories

## Contributing

This project demonstrates modern Spring Boot development practices and can serve as a reference for:
- AI service integration patterns
- Caching strategies in Spring applications
- RESTful API design
- Enterprise Java educational content development

---

**🚀 Powered by Spring Boot | 🐠 Built for Payara Qube | 🤖 Enhanced by AI**