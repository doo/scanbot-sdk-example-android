package com.example.scanbot.doc_code_snippet.rtu_ui

import io.scanbot.sdk.ui_v2.common.PolygonOutlineMode
import io.scanbot.sdk.ui_v2.document.configuration.DocumentScanningFlow
import io.scanbot.sdk.ui_v2.document.configuration.ShutterButtonMode

fun cameraToolbarAccessibilityLabels() {
    // @Tag("Camera screen: toolbar labels")
    val configuration = DocumentScanningFlow().apply {
        screens.camera.toolbar.apply {
            importButton.title.visible = true
            autoSnappingModeButton.title.visible = true
            manualSnappingModeButton.title.visible = true
            torchOnButton.title.visible = true
            torchOffButton.title.visible = true
        }
    }
    // @EndTag("Camera screen: toolbar labels")
}

fun cameraNonAnimatedShutterButton() {
    // @Tag("Camera screen: non-animated shutter button")
    val configuration = DocumentScanningFlow().apply {
        screens.camera.toolbar.shutterButton.mode = ShutterButtonMode.NON_ANIMATED
    }
    // @EndTag("Camera screen: non-animated shutter button")
}

fun reviewReorderAccessibilityControls() {
    // @Tag("Review screen: reorder accessibility controls")
    val configuration = DocumentScanningFlow().apply {
        screens.reorderPages.menu.visible = true
    }
    // @EndTag("Review screen: reorder accessibility controls")
}

fun reviewZoomAccessibilityControls() {
    // @Tag("Review screen: zoom accessibility controls")
    val configuration = DocumentScanningFlow().apply {
        screens.review.zoomOverlay.controlButton.visible = true
    }
    // @EndTag("Review screen: zoom accessibility controls")
}

fun croppingAccessibilityControls() {
    // @Tag("Cropping screen: accessibility controls")
    val configuration = DocumentScanningFlow().apply {
        screens.cropping.accessibilityToolbar.visible = true
    }
    // @EndTag("Cropping screen: accessibility controls")
}

fun cameraPolygonOutlineMode() {
    // @Tag("Camera screen: polygon outline mode")
    val configuration = DocumentScanningFlow().apply {
        screens.camera.polygon.outlineMode = PolygonOutlineMode.STROKE
    }
    // @EndTag("Camera screen: polygon outline mode")
}

fun croppingPolygonOutlineMode() {
    // @Tag("Cropping screen: polygon outline mode")
    val configuration = DocumentScanningFlow().apply {
        screens.cropping.croppingPolygonOutlineMode = PolygonOutlineMode.STROKE
    }
    // @EndTag("Cropping screen: polygon outline mode")
}
