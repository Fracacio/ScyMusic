<h1 align="center" style="font-weight: bold;">ScyMusic</h1>

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
![Postgres](https://img.shields.io/badge/postgres-%23316192.svg?style=for-the-badge&logo=postgresql&logoColor=white)

<p align="center"><b>A Java application for exploring artists and music, integrating external API data and persisting information in a relational database.</b></p>

<details open="open">
<summary>Table of Contents</summary>
  
- [Screenshots](#screenshots)
- [Getting Started](#started)
  - [Prerequisites](#prerequisites)
  - [Cloning](#cloning)
  - [Environment Variables](#environment-variables)
  - [Starting](#starting)
- [Features](#features)
- [Technologies](#technologies)
- [External API](#external-api)
- [Project Structure](#structure)
- [License](#license)
- [Contributing](#contribute)

</details>

<h2 id="screenshots">Screenshots</h2>

### Main Menu

<img width="459" height="236" alt="image" src="https://github.com/user-attachments/assets/f67b6729-a4eb-47d0-b6cf-195404530ffe" />

### Artist Registration

<img width="628" height="244" alt="image" src="https://github.com/user-attachments/assets/eecf864e-2e76-41af-b50d-702cfe62a739" />

### Music Search

<img width="1721" height="246" alt="image" src="https://github.com/user-attachments/assets/2c4e6ccc-5224-4a50-a315-62897ca65a13" />

<h2 id="started">Getting Started</h2>

Follow the instructions below to run ScyMusic locally.

<h3 id="prerequisites">Prerequisites</h3>

Before starting, make sure you have installed:

- [Java JDK](https://www.oracle.com/java/technologies/downloads/)
- [Maven](https://maven.apache.org/)
- [PostgreSQL](https://www.postgresql.org/)
- [Git](https://git-scm.com/)

<h3 id="cloning">Cloning</h3>

Clone the repository:

```bash
git clone https://github.com/YOUR_USERNAME/ScyMusic.git
```

Navigate to the project directory:

```bash
cd ScyMusic
```

<h3 id="environment-variables">Environment Variables</h3>

ScyMusic uses system environment variables to configure the PostgreSQL database connection.

Configure the following variables in your operating system:

```text
DB_USERNAME=your_database_username
DB_PASSWORD=your_database_password
```

Make sure these variables match the placeholders configured in your `application.properties` file.

After configuring the variables, restart your terminal or IDE if necessary.

Also, make sure PostgreSQL is running and the `scymusic` database has been created.

<h3 id="starting">Starting</h3>

Run the application using Maven:

```bash
mvn spring-boot:run
```

Alternatively, you can run the application directly through your preferred Java IDE.

<h2 id="features">Features</h2>

- **Artist Registration:** Search for artists through the external API and save their information locally.
- **Music Registration:** Retrieve an artist's tracks and persist their information in the database.
- **Music Listing:** Browse registered music.
- **Artist-Based Search:** Find music associated with a specific artist.
- **Artist Information:** Explore information about registered artists.


<h2 id="technologies">Technologies</h2>

- **Java:** Main programming language.
- **Spring Data JPA:** Database interaction and persistence.
- **Hibernate:** ORM implementation.
- **PostgreSQL:** Relational database.
- **Jackson:** JSON serialization and deserialization.
- **Maven:** Dependency management and project build.


<h2 id="external-api">External API</h2>

ScyMusic uses the **AudioMeta API** to retrieve artist and music information.

For more information about available endpoints and API usage, check the official documentation:

[AudioMeta API Documentation](https://audiometa.io/dashboard/api/docs)


<h2 id="structure">Project Structure</h2>

```text
src/
 └── main/
     ├── java/
     │   └── br/com/allyson/scymusic/
     │       ├── model/
     │       ├── repository/
     │       ├── service/
     │       └── principal/
     │
     └── resources/
         └── application.properties
```


<h2 id="license">License</h2>

This project is licensed under the [MIT License](LICENSE).


<h2 id="contribute">Contributing</h2>

Contributions are welcome!

If you want to contribute:

1. Fork this repository.
2. Create a new branch:

```bash
git checkout -b feature/your-feature
```

3. Commit your changes:

```bash
git commit -m "feat: add your feature"
```

4. Push your branch:

```bash
git push origin feature/your-feature
```

5. Open a Pull Request describing your changes.

