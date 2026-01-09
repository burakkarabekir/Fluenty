package com.bksd.fluenty.home.presentation

sealed interface HomeAction {
    data class OnDailyTopicClick(val dailyTopic: DailySpeakingTopic) : HomeAction

    data object OnRecordClick : HomeAction
    data object OnAudioPermissionGranted : HomeAction
    data class OnRecordingProgress(val durationSeconds: Int, val waveformData: List<Float>) : HomeAction
    data object OnStopRecording : HomeAction
    data object OnCancelRecording : HomeAction

}