package com.frzy.control.mock

import com.frzy.control.data.NetworkClient

class MockNetworkClient : NetworkClient("http://mock", "mock-key") {
    override suspend fun post(endpoint: String, payload: Any): String {
        return "{"success": true}"
    }
    
    override suspend fun get(endpoint: String): String {
        return "{"data": []}"
    }
}
