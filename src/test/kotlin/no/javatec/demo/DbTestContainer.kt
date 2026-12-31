package no.javatec.demo

import org.testcontainers.postgresql.PostgreSQLContainer

object DbTestContainer {
    private lateinit var instance: PostgreSQLContainer

    fun start() {
        if (::instance.isInitialized) return

        instance = PostgreSQLContainer("postgres:19")
        instance.start()
        System.setProperty("datasources.default.url", instance.jdbcUrl)
        System.setProperty("datasources.default.username", instance.username)
        System.setProperty("datasources.default.password", instance.password)
    }

    fun stop() {
        instance.stop()
    }
}
