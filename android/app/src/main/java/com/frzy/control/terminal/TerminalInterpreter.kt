package com.frzy.control.terminal

class TerminalInterpreter {
    fun interpret(command: String): String {
        return when {
            command.startsWith("lock") -> "device_locked"
            command.startsWith("unlock") -> "device_unlocked"
            command.startsWith("get location") -> "0.0,0.0"
            else -> "unknown_command"
        }
    }
}
