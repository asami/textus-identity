import org.goldenport.cozy.CozyPlugin.autoImport._

ThisBuild / organization := "org.textus"
ThisBuild / version := "0.1.0-SNAPSHOT"

lazy val root = (project in file("."))
  .enablePlugins(org.goldenport.cozy.CozyPlugin)
  .settings(
    Global / excludeLintKeys += cozyPackaging,
    name := "textus-identity",
    scalaVersion := "3.3.7",
    scalacOptions ++= Seq("-deprecation", "-feature", "-unchecked"),
    cozyPackaging := "sar",
    cozySourceDir := baseDirectory.value,
    cozySarName := s"${moduleName.value}-${version.value}",
    cozyManifestMetadata ++= Map(
      "subsystem" -> "textus-identity",
      "boundedContext" -> "identity",
      "component" -> "textus-user-account"
    ),
    resolvers ++= Seq(
      Resolver.defaultLocal,
      Resolver.mavenLocal,
      "SimpleModeling.org" at "https://www.simplemodeling.org/maven"
    ),
    libraryDependencies ++= Seq(
      "org.goldenport" %% "goldenport-cncf" % "0.3.14-SNAPSHOT",
      "org.scalatest" %% "scalatest" % "3.2.19" % Test
    ),
    Test / fork := false
  )
