# spark-min.g8

This is a minimal `g8` template for quickly setting up a Spark project using sbt. It provides a basic structure for developing Spark applications in Scala.

## Usage

To create a new project from this template, run the following command:

```bash
sbt new file:///Users/dhruv/msai/bigdata/spark-min.g8
```

You will be prompted to enter a name for your new project.

## Features

*   **Spark Integration**: Configured with core Spark dependencies.
*   **sbt Build**: Uses sbt for project management and dependency resolution.
*   **Minimal Setup**: Provides a bare-bones project structure to get started quickly.
*   **Forked JVM for Spark**: Ensures Spark runs correctly by forking a new JVM.
*   **MLLib Out of the Box**: Comes with Machine Learning Library imported.

## Generated Project Structure

The generated project will include:

*   `build.sbt`: sbt build definition.
*   `project/`: sbt project files.
*   `src/main/scala/<your-project-name>/Main.scala`: A simple `Main` object as a starting point.
*   `.gitignore`: Basic Git ignore file.
*   `README.md`: A README file for the generated project.

For details on the generated project, please refer to its `README.md` file.
