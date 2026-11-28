package com.frzy.control

import android.content.Context
import com.frzy.control.data.SessionStore
import com.frzy.control.location.LocationManager
import com.frzy.control.automation.AutomationEngine
import com.frzy.control.terminal.TerminalInterpreter

class AppContainer(val context: Context) {
    val sessionStore = SessionStore(context)
    val locationManager = LocationManager(context)
    val automationEngine = AutomationEngine(context)
    val terminalInterpreter = TerminalInterpreter()
}
