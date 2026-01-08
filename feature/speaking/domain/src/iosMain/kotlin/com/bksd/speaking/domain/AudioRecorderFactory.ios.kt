package com.bksd.speaking.domain

internal actual fun createAudioRecorder(): AudioRecorder = IosAudioRecorder()