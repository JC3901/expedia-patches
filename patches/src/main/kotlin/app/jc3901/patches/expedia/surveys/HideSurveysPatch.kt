package app.jc3901.patches.expedia.surveys

import app.jc3901.patches.expedia.shared.Constants.COMPATIBILITY_EXPEDIA
import app.jc3901.patches.expedia.shared.methodOf
import app.jc3901.patches.expedia.shared.methodsOf
import app.jc3901.patches.expedia.shared.returnEarly
import app.morphe.patcher.patch.bytecodePatch

private const val QUALTRICS_SURVEY = "Lcom/expedia/bookings/survey/QualtricsSurveyImpl;"

@Suppress("unused")
val hideSurveysPatch = bytecodePatch(
    name = "Hide surveys",
    description = "Stops the Qualtrics feedback surveys that pop up over the app (\"How was your experience?\").",
    default = true
) {
    category("App")
    compatibleWith(COMPATIBILITY_EXPEDIA)

    execute {
        // Screens ask whether to show a survey, then show it through the survey impl or straight
        // through the adapter (trips pages). Say no and show nothing.
        methodOf(QUALTRICS_SURVEY, "shouldShowSurvey").returnEarly()
        methodsOf(QUALTRICS_SURVEY, "showSurvey").forEach { it.returnEarly() }
        methodOf("Lcom/expedia/bookings/survey/SurveyAdapter;", "showSurvey").returnEarly()
    }
}
