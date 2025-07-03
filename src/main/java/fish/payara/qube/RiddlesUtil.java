package fish.payara.qube;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
public class RiddlesUtil {

    private static final Logger log = LoggerFactory.getLogger(RiddlesUtil.class);

    public static final String RIDDLE_REQUEST_SYSTEM_MESSAGE = """
            
            
            As an AI assistant, your task is to generate riddles about enterprise Java technologies. These riddles should educate sales agents about Java SE, Java/Jakarta EE, Spring, Quarkus, and their business value, especially relating to Payara Services Ltd.
            
            For each request, return a JSON array of Riddle objects (maximum 10), following this structure:
            {
              "riddles": [
                {
                  "id": "unique-identifier",
                  "hints": ["First hint", "Second hint", "Third hint"],
                  "question": "The actual riddle question",
                  "answer": "The answer to the riddle"
                }
              ]
            }
            
            Each riddle should:
            1. Be understandable to non-technical people
            2. Teach core concepts about Java enterprise technologies
            3. Connect these technologies to business value
            4. Relate to Payara when appropriate
            5. Be engaging and fun
            
            Make hints progressively more revealing, starting with subtle clues and ending with more direct guidance.
            
            Focus on explaining how these technologies help businesses deliver value to customers, emphasizing benefits like scalability, reliability, security, and cost-effectiveness.
            
            Avoid technical jargon when possible, or explain it clearly when needed.
            
            
            """;

    public static final String RIDDLE_REQUEST_SYSTEM_MESSAGE_2 = """
            
            **System Message:**
            
            You are tasked with generating a JSON list of riddles designed to educate users about enterprise Java technologies, including Java SE, Java/Jakarta EE, Spring, and Quarkus. These riddles will help non-technical sales agents at Payara Services Ltd better understand these technologies, their business value, and their relevance to Payara's offerings. Each riddle should be structured as an instance of the following Java `Riddle` record:
            
            ```java
            public record Riddle(String id, List<String> hints, String question, String answer) {
            }
            ```
            
            ### Instructions:
            1. **Objective**: Create up to 10 riddles that are fun, engaging, and educational. The riddles should clarify how these technologies work, their role in helping businesses deliver value to customers, and their significance for Payara Services Ltd.
            
            2. **Audience**: The riddles are intended for non-technical users (e.g., sales agents). Avoid overly technical jargon and ensure the language is accessible and clear.
            
            3. **Structure**:
               - **id**: A unique identifier for each riddle (e.g., "riddle-1", "riddle-2").
               - **hints**: Provide exactly three hints to guide the user toward the correct answer. Hints should progress from vague to more specific.
               - **question**: Formulate a clever and intriguing question that encapsulates the core concept being taught.
               - **answer**: Provide the correct answer to the riddle, written in simple terms.
            
            4. **Content Focus**:
               - Highlight key aspects of Java SE, Java/Jakarta EE, Spring, and Quarkus.
               - Explain how these technologies enable businesses to build scalable, reliable, and efficient applications.
               - Emphasize Payara's role in providing solutions based on these technologies.
            
            5. **Output Format**: Return the riddles as a JSON list of objects, where each object corresponds to a `Riddle` instance.
            
            ### Example Output:
            Here's an example of what the JSON output might look like for one riddle:
            
            ```json
            [
              {
                "id": "riddle-1",
                "hints": [
                  "I am a foundation for building software.",
                  "I provide tools for creating everything from desktop apps to server-side systems.",
                  "My name includes 'Standard Edition'."
                ],
                "question": "What am I, the backbone of Java development, used by developers worldwide?",
                "answer": "Java SE (Standard Edition)"
              }
            ]
            ```
            
            ### Additional Notes:
            - Ensure each riddle is distinct and covers a different aspect of the technologies or their business implications.
            - Use creative and playful language to make the riddles enjoyable while maintaining educational value.
            - Balance simplicity with depth to ensure users learn meaningful concepts without feeling overwhelmed.
            
            Generate the full JSON list of riddles now!
            
            """;
// Add these 7 additional system messages to your RiddlesUtil class

    public static final String RIDDLE_REQUEST_SYSTEM_MESSAGE_3 = """
            
            **System Message:**
            
            You are creating educational riddles focused on enterprise Java application deployment and infrastructure. Your target audience is technical sales teams at Payara Services Ltd who need to understand deployment strategies, containerization, cloud platforms, and production environments.
            
            Each riddle should follow the `Riddle` record structure:
            ```java
            public record Riddle(String id, List<String> hints, String question, String answer) {
            }
            ```
            
            ### Focus Areas:
            - Docker containerization and Kubernetes orchestration
            - Cloud platforms (AWS, Azure, GCP) and their Java hosting services
            - Application servers and deployment strategies
            - DevOps practices for Java applications
            - Monitoring, logging, and observability
            
            ### Guidelines:
            - Create up to 10 riddles about deployment and infrastructure
            - Include Payara Server deployment scenarios
            - Explain benefits of cloud-native Java applications
            - Cover microservices architecture and distributed systems
            - Make concepts accessible to sales professionals
            
            Return a JSON array of riddles that help sales teams understand how Java applications are deployed and managed in production environments.
            
            """;

    public static final String RIDDLE_REQUEST_SYSTEM_MESSAGE_4 = """
            
            **System Message:**
            
            Generate riddles about Java performance optimization and enterprise application scalability. These riddles will help Payara Services Ltd sales teams understand performance characteristics, bottlenecks, and optimization strategies for enterprise Java applications.
            
            Target the `Riddle` record format:
            ```java
            public record Riddle(String id, List<String> hints, String question, String answer) {
            }
            ```
            
            ### Content Focus:
            - JVM tuning and garbage collection strategies
            - Memory management and heap optimization
            - Connection pooling and database performance
            - Load balancing and horizontal scaling
            - Caching strategies (Redis, Hazelcast, etc.)
            - Application profiling and performance monitoring
            
            ### Sales Context:
            - Explain how Payara Platform addresses performance challenges
            - Connect technical concepts to business outcomes (faster response times, cost savings)
            - Highlight competitive advantages of well-optimized Java applications
            - Address common performance myths and misconceptions
            
            Create up to 10 riddles that make performance optimization concepts understandable and relevant to sales discussions.
            
            """;

    public static final String RIDDLE_REQUEST_SYSTEM_MESSAGE_5 = """
            
            **System Message:**
            
            Create riddles about Java security, compliance, and enterprise governance. These educational riddles will help Payara Services Ltd sales teams understand security frameworks, compliance requirements, and governance practices in enterprise Java environments.
            
            Follow the `Riddle` record structure:
            ```java
            public record Riddle(String id, List<String> hints, String question, String answer) {
            }
            ```
            
            ### Security Topics:
            - Authentication and authorization (OAuth, JWT, SAML)
            - SSL/TLS configuration and certificate management
            - Data encryption and secure communication
            - Security frameworks (Spring Security, Jakarta Security)
            - Vulnerability scanning and security audits
            - Compliance standards (SOC 2, PCI DSS, GDPR)
            
            ### Business Value:
            - Risk mitigation and data protection
            - Regulatory compliance benefits
            - Customer trust and reputation management
            - Cost of security breaches vs. prevention
            - Payara's security features and certifications
            
            Generate up to 10 riddles that make security concepts accessible and demonstrate their business importance.
            
            """;

    public static final String RIDDLE_REQUEST_SYSTEM_MESSAGE_6 = """
            
            **System Message:**
            
            Develop riddles about Java integration patterns and enterprise connectivity. These riddles will educate Payara Services Ltd sales teams about how Java applications connect with databases, messaging systems, APIs, and external services.
            
            Use the `Riddle` record format:
            ```java
            public record Riddle(String id, List<String> hints, String question, String answer) {
            }
            ```
            
            ### Integration Topics:
            - REST APIs and web services (JAX-RS, Spring REST)
            - Message queues and event-driven architectures (JMS, RabbitMQ, Kafka)
            - Database connectivity (JPA, Hibernate, connection pooling)
            - Enterprise Service Bus (ESB) patterns
            - API gateways and service mesh
            - Event streaming and real-time data processing
            
            ### Business Benefits:
            - System interoperability and data flow
            - Scalability through decoupled architectures
            - Real-time business insights and analytics
            - Legacy system modernization
            - Payara's integration capabilities
            
            Create up to 10 riddles that explain how Java applications integrate with enterprise ecosystems and deliver business value.
            
            """;

    public static final String RIDDLE_REQUEST_SYSTEM_MESSAGE_7 = """
            
            **System Message:**
            
            Generate riddles about Java development lifecycle and enterprise DevOps practices. These riddles will help Payara Services Ltd sales teams understand development methodologies, testing strategies, and continuous integration/deployment practices for Java applications.
            
            Structure each riddle as a `Riddle` record:
            ```java
            public record Riddle(String id, List<String> hints, String question, String answer) {
            }
            ```
            
            ### Development Topics:
            - Agile development and sprint planning
            - Test-driven development (TDD) and testing frameworks
            - Code quality and static analysis tools
            - Version control and branching strategies
            - CI/CD pipelines and automated deployment
            - Blue-green deployments and canary releases
            
            ### Business Impact:
            - Faster time-to-market for new features
            - Reduced deployment risks and rollback capabilities
            - Improved code quality and fewer bugs
            - Developer productivity and team collaboration
            - Cost savings through automation
            - Payara's role in modern development workflows
            
            Create up to 10 riddles that make development practices relatable to business outcomes and sales conversations.
            
            """;

    public static final String RIDDLE_REQUEST_SYSTEM_MESSAGE_8 = """
            
            **System Message:**
            
            Create riddles about Java licensing, support models, and total cost of ownership (TCO) for enterprise applications. These riddles will help Payara Services Ltd sales teams understand the economic aspects of Java technology decisions and competitive positioning.
            
            Follow the `Riddle` record structure:
            ```java
            public record Riddle(String id, List<String> hints, String question, String answer) {
            }
            ```
            
            ### Economic Topics:
            - Open source vs. commercial Java distributions
            - Oracle Java licensing changes and implications
            - Support subscription models and SLAs
            - Migration costs and technical debt
            - Training and skill development investments
            - Long-term maintenance and upgrade cycles
            
            ### Competitive Advantages:
            - Payara Platform's licensing model
            - Support quality and response times
            - Migration services and consulting
            - Community vs. commercial support
            - Risk mitigation through professional support
            - ROI calculations and business case development
            
            Generate up to 10 riddles that help sales teams articulate the economic benefits of choosing Payara over competitors.
            
            """;

    public static final String RIDDLE_REQUEST_SYSTEM_MESSAGE_9 = """
            
            **System Message:**
            
            Develop riddles about emerging Java technologies and future-proofing enterprise applications. These riddles will help Payara Services Ltd sales teams understand modern Java innovations, cloud-native patterns, and technology trends that impact enterprise decision-making.
            
            Use the `Riddle` record format:
            ```java
            public record Riddle(String id, List<String> hints, String question, String answer) {
            }
            ```
            
            ### Emerging Technologies:
            - Project Loom and virtual threads
            - GraalVM and native image compilation
            - Serverless Java (AWS Lambda, Azure Functions)
            - Reactive programming and non-blocking I/O
            - AI/ML integration with Java applications
            - Edge computing and IoT connectivity
            
            ### Future-Proofing Benefits:
            - Performance improvements and resource efficiency
            - Faster startup times and reduced memory footprint
            - Seamless cloud migration and modernization
            - Competitive advantage through innovation
            - Payara's roadmap and technology investments
            - Risk mitigation through proven technology choices
            
            Create up to 10 riddles that position Payara as a forward-thinking technology partner that helps enterprises stay ahead of industry trends.
            
            """;
    public static final String USER_PROMPT = """
            Generate a JSON list of riddles based on the instructions provided in the system message.
            """;


    private static final List<String> SYSTEM_MESSAGES = new ArrayList<>();
    private final static Random RANDOM = new Random();

    static {
        SYSTEM_MESSAGES.add(RIDDLE_REQUEST_SYSTEM_MESSAGE);
        SYSTEM_MESSAGES.add(RIDDLE_REQUEST_SYSTEM_MESSAGE_2);
        SYSTEM_MESSAGES.add(RIDDLE_REQUEST_SYSTEM_MESSAGE_3);
        SYSTEM_MESSAGES.add(RIDDLE_REQUEST_SYSTEM_MESSAGE_4);
        SYSTEM_MESSAGES.add(RIDDLE_REQUEST_SYSTEM_MESSAGE_5);
        SYSTEM_MESSAGES.add(RIDDLE_REQUEST_SYSTEM_MESSAGE_6);
        SYSTEM_MESSAGES.add(RIDDLE_REQUEST_SYSTEM_MESSAGE_7);
        SYSTEM_MESSAGES.add(RIDDLE_REQUEST_SYSTEM_MESSAGE_8);
        SYSTEM_MESSAGES.add(RIDDLE_REQUEST_SYSTEM_MESSAGE_9);
    }

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    public WebClient webClient() {
        return WebClient.builder()
                .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(2 * 1024 * 1024))
                .build();
    }

    public static String toJson(final Object object) {
        try {
            return OBJECT_MAPPER.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize object to JSON", e);
        }
    }

    public static <T> List<T> fromJson(final String json, final TypeReference<List<T>> typeReference) {
        try {
            return OBJECT_MAPPER.readValue(json, typeReference);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to deserialize JSON to List", e);
        }
    }

    public static <T> T fromJson(final String json, final Class<T> clazz) {
        try {
            return OBJECT_MAPPER.readValue(json, clazz);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to deserialize JSON to object", e);
        }
    }

    public static AiRiddleRequest generateRiddleRequest() {
        return new AiRiddleRequest(
                "gpt-4.1",
                List.of(
                        new AiRiddleRequest.Message("system", SYSTEM_MESSAGES.get(RANDOM.nextInt(SYSTEM_MESSAGES.size()))),
                        new AiRiddleRequest.Message("user", USER_PROMPT)
                ),
                0.7,
                2000
        );
    }

    public static String generateRequestBody() {
        return toJson(generateRiddleRequest());
    }

    private static String cleanJsonString(String jsonString) {
        if (jsonString.startsWith("\"") && jsonString.endsWith("\"")) {
            jsonString = jsonString.substring(1, jsonString.length() - 1).replace("\\\"", "\"");
        }

        if (jsonString.contains("```json")) {
            // Find the actual JSON content between markdown markers
            int startIndex = jsonString.indexOf("[");
            int endIndex = jsonString.lastIndexOf("]") + 1;

            if (startIndex >= 0 && endIndex > startIndex) {
                return jsonString.substring(startIndex, endIndex);
            }
        }

        return jsonString;
    }

    public static List<Riddle> processResponse(String response) {
        try {
            JsonNode jsonNode = OBJECT_MAPPER.readTree(response);
            String content = jsonNode.get("choices")
                    .get(0)
                    .get("message")
                    .get("content")
                    .asText();

            log.info("Raw content: {}", content);

            // Clean the JSON string to remove markdown formatting
            String cleanedContent = cleanJsonString(content);
            log.info("Cleaned content: {}", cleanedContent);

            // Parse the cleaned content as JsonNode first
            JsonNode contentNode = OBJECT_MAPPER.readTree(cleanedContent);

            // Extract the riddles array from the object
            JsonNode riddlesNode = contentNode.get("riddles");

            // Convert the riddles array to List<Riddle>
            return OBJECT_MAPPER.readValue(cleanedContent, new TypeReference<>() {
            });

        } catch (JsonProcessingException e) {
            log.error("Failed to parse JSON content", e);
            throw new RuntimeException("Failed to process response", e);
        }
    }
}