package app.jc3901.patches.expedia.prompts

import app.jc3901.patches.expedia.shared.Constants.COMPATIBILITY_EXPEDIA
import app.jc3901.patches.expedia.shared.methodOf
import app.jc3901.patches.expedia.shared.returnEarly
import app.morphe.patcher.patch.bytecodePatch

@Suppress("unused")
val disableRatingAndUpdatePromptsPatch = bytecodePatch(
    name = "Disable rating and update prompts",
    description = "Stops the \"Rate this app\" Google Play review prompt and the Play Store update prompt. A " +
            "patched app can't update from the Play Store anyway: update by patching a newer version.",
    default = true
) {
    category("App")
    compatibleWith(COMPATIBILITY_EXPEDIA)

    execute {
        // Every in-app review starts by asking Google Play for a review flow here. Without an
        // answer, the app never shows the review card.
        methodOf("Lcom/expedia/bookings/androidcommon/inappreview/InAppReviewFactoryImpl;", "create").returnEarly()

        // The Play Store's "update available" prompt is only checked for when this says yes.
        methodOf("Lcom/expedia/bookings/appupdate/AppUpdateEligibilityCheck;", "shouldCheckForAppUpdate").returnEarly()
    }
}
