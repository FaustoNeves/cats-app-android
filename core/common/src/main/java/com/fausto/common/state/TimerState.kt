package com.fausto.common.state

data class TimerState(
    var currentCountdown: Int = 0
)

const val ONE_SECOND_IN_MILLISECONDS = 1000L
const val SCREEN_REDIRECTION_TIME_IN_SECONDS = 5
const val RESEND_EMAIL_VERIFICATION_IN_SECONDS = 45
const val FINISH_COUNTDOWN = 0