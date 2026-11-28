# Simple RAG Application

A Retrieval-Augmented Generation (RAG) application built using Java and Spring Boot. It allows users to upload PDF documents and ask questions about their content using Google's Gemini AI.

The application uses vector embeddings and semantic similarity search to retrieve relevant information from uploaded documents before generating AI-powered responses.

## 🚀 Features

- **PDF Upload:** Upload PDF documents through REST APIs.
- **Text Extraction:** Extract text from PDF documents using Spring AI.
- **Text Chunking:** Split extracted text into smaller chunks using TokenTextSplitter.
- **Embedding Generation:** Generate 3072-dimensional vector embeddings using Google's Gemini Embedding API.
- **Vector Storage:** Store document chunks, metadata, and embeddings in PostgreSQL using pgvector.
- **Semantic Search:** Retrieve relevant document chunks based on user questions.
- **AI-Powered Responses:** Use Gemini Chat Model to generate responses based on retrieved document context.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot | Backend application |
| Spring AI | AI integration and RAG implementation |
| Google Gemini API | Embedding generation and response generation |
| PostgreSQL | Relational database |
| pgvector | Vector storage and similarity search |
| Docker | PostgreSQL containerization |
| Gradle | Dependency management and build |
| Postman | API testing |
| IntelliJ IDEA | Development environment |

## 🏗️ RAG Architecture

```text
             DOCUMENT INGESTION

                PDF Upload
                    |
                    v
             PDF Text Extraction
                    |
                    v
                Text Chunking
                    |
                    v
             Gemini Embeddings
                    |
                    v
             Vector Generation
                    |
                    v
          PostgreSQL + pgvector
                    |
                    |
                    v
             QUERY PROCESSING

              User Question
                    |
                    v
             Gemini Embedding
                    |
                    v
           Vector Similarity Search
                    |
                    v
          Retrieve Relevant Chunks
                    |
                    v
           Gemini Chat Model
                    |
                    v
             Generated Answer
```

## ⚙️ Prerequisites

Make sure you have installed:

- Java 21
- Docker and Docker Compose
- PostgreSQL with pgvector support (or use the provided Docker configuration)
- Gradle
- Google Gemini API key
- Postman (optional, for API testing)

## 🔧 Configuration

Configure your `application.properties` file.

Example:

```properties
# Application
spring.application.name=RAGApplication
server.port=8080

# Gemini Chat Model
spring.ai.google.genai.api-key=${GEMINI_API_KEY}

# Gemini Embedding Model
spring.ai.google.genai.embedding.api-key=${GEMINI_API_KEY}
spring.ai.google.genai.embedding.text.model=gemini-embedding-001
spring.ai.google.genai.embedding.text.dimensions=3072

# PostgreSQL
spring.datasource.url=jdbc:postgresql://localhost:5433/simple_rag_db
spring.datasource.username=kashi
spring.datasource.password=${DB_PASSWORD}

# PGVector
spring.ai.vectorstore.pgvector.initialize-schema=true
spring.ai.vectorstore.pgvector.dimensions=3072
```

Set your environment variables:

```bash
export GEMINI_API_KEY=your_gemini_api_key
export DB_PASSWORD=your_database_password
```

**Important:** Keep API keys and database passwords out of GitHub. Do not commit your actual credentials.

## 🐳 Database Setup

Start PostgreSQL with pgvector using Docker Compose:

```bash
docker compose up -d
```

Connect to the PostgreSQL container:

```bash
docker compose exec pgvector psql -U kashi -d simple_rag_db
```

Enable the pgvector extension:

```sql
CREATE EXTENSION IF NOT EXISTS vector;
```

## ▶️ Running the Application

Clone the repository:

```bash
git clone git@github.com:KASHI220/SimpleRAGApplication.git
```

Navigate to the project:

```bash
cd SimpleRAGApplication
```

Start the database:

```bash
docker compose up -d
```

Run the Spring Boot application:

```bash
./gradlew bootRun
```

The application runs at:

```text
http://localhost:8080
```

## 🧪 API Testing

### 1. Upload PDF

**Endpoint:**

```http
POST /api/upload
```

Use Postman:

1. Select POST.
2. Enter `http://localhost:8080/api/upload`.
3. Select Body → form-data.
4. Set the key to `file`.
5. Change the field type to File.
6. Select your PDF document.
7. Send the request.

The application extracts text, creates chunks, generates embeddings, and stores them in PostgreSQL.

### 2. Ask Questions

Use the question/retrieval endpoint implemented in the application to submit natural-language questions about the uploaded document.

The application retrieves relevant document chunks through vector similarity search and uses Gemini to generate a response.

## 🗄️ Verify Vector Storage

Connect to PostgreSQL and execute:

```sql
SELECT COUNT(*) FROM vector_store;
```

Check embedding dimensions:

```sql
SELECT vector_dims(embedding)
FROM vector_store
LIMIT 5;
```

Expected embedding dimension:

```text
3072
```

## 📚 Key Concepts Learned

- Retrieval-Augmented Generation (RAG)
- Large Language Model API integration
- Text embeddings
- Token-based text chunking
- Vector databases
- Semantic similarity search
- PostgreSQL and pgvector
- Spring AI integration
- Docker-based database setup
- REST API development

## 🔮 Future Enhancements

- User authentication and authorization.
- Multi-user document management.
- Document-specific retrieval.
- Improved retrieval accuracy using hybrid search.
- Conversation history.
- Source references in generated answers.
- Better handling of questions that cannot be answered from uploaded documents.

## 👨‍💻 Author

**KASHI220**

GitHub: https://github.com/KASHI220
