package com.jel.taskflow.tasks.framework.workers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.jel.taskflow.tasks.domain.repository.UserPreferencesRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Schedules the daily notification alarm again after an event that removes it or makes it fire at
 * the wrong time: a reboot or an app update (both clear the alarm), and a change of the clock or
 * the time zone (the alarm keeps the old wall-clock time).
 */
@AndroidEntryPoint
class BootReceiver : BroadcastReceiver() {

    @Inject
    lateinit var preferencesRepository: UserPreferencesRepository

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action in RESCHEDULE_ACTIONS) {
            val pendingResult = goAsync()

            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val notifSettings = preferencesRepository.notificationSettingsFlow.first()

                    NotificationScheduler.scheduleNextAlarm(
                        context = context,
                        hour = notifSettings.hour,
                        minute = notifSettings.minute,
                        selectedDays = notifSettings.days
                    )
                } finally {
                    pendingResult.finish()
                }
            }
        }
    }

    private companion object {
        val RESCHEDULE_ACTIONS = setOf(
            Intent.ACTION_BOOT_COMPLETED,
            "android.intent.action.QUICKBOOT_POWERON",
            Intent.ACTION_TIME_CHANGED,
            Intent.ACTION_TIMEZONE_CHANGED,
            Intent.ACTION_MY_PACKAGE_REPLACED
        )
    }
}
