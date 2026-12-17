import sbt.*

object AppDependencies {

  import play.sbt.PlayImport.*

  val boostrapVersion = "10.10.0"

  val compile: Seq[ModuleID] = Seq(
    ws,
    "uk.gov.hmrc" %% "bootstrap-backend-play-30" % boostrapVersion,
    "uk.gov.hmrc" %% "domain-play-30"            % "13.0.0",
    "uk.gov.hmrc" %% "domain-test-play-30" % "13.0.0" % Test
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"       %% "bootstrap-test-play-30" % boostrapVersion,
    "org.scalatestplus" %% "scalacheck-1-18"        % "3.2.19.0"
  ).map(_ % Test)

  def apply(): Seq[ModuleID] = compile ++ test
}
