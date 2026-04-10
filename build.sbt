name := "scala-play-cat-game"

version := "0.1.0-SNAPSHOT"

scalaVersion := "3.3.3"

lazy val root = (project in file("."))
  .enablePlugins(PlayScala)
  .settings(
    libraryDependencies += guice
  )
