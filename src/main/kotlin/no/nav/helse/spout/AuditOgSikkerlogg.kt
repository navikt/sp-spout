package no.nav.helse.spout

import no.nav.sykepenger.libs.logging.Oppslagslogger
import org.slf4j.LoggerFactory
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.util.UUID

internal object AuditOgSikkerlogg {
    internal fun logg(
        message: String,
        navIdent: String,
        fødselsnummer: String?,
        tidspunkt: LocalDateTime,
        eventName: String,
        id: UUID,
        begrunnelse: String,
    ) {
        if (fødselsnummer == null) return sikkerlogg.info(message)
        val auditMelding =
            oppslagslogger.logg(
                eventClassId = "audit:update",
                suid = navIdent,
                duid = fødselsnummer,
                "request" to eventName,
                "sproc" to id.toString(),
                "msg" to begrunnelse,
                end = ZonedDateTime.of(tidspunkt, ZoneId.of("Europe/Oslo")).toInstant(),
            )
        sikkerlogg.info("$message\nAudit:\n\t$auditMelding")
    }

    private val oppslagslogger = Oppslagslogger(deviceProduct = "Spout", name = "Sporingslogg")
    private val sikkerlogg = LoggerFactory.getLogger("tjenestekall")
}
