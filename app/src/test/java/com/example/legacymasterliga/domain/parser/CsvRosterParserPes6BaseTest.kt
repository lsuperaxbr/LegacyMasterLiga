package com.example.legacymasterliga.domain.parser

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CsvRosterParserPes6BaseTest {
    @Test
    fun `parses pes6 base row with external id and attributes`() {
        val header = "Nome;Time;Posição;Geral;Altura;Pé;Nacionalidade;Camisa;ID PES;" +
            "ATTACK;DEFENCE;BALANCE;STAMINA;SPEED;ACCELERATION;RESPONSE;AGILITY;" +
            "DRIBBLE ACCURACY;DRIBBLE SPEED;SHORT PASS ACCURACY;SHORT PASS SPEED;" +
            "LONG PASS ACCURACY;LONG PASS SPEED;SHOT ACCURACY;SHOT POWER;SHOT TECHNIQUE;" +
            "FREE KICK ACCURACY;SWERVE;HEADING;JUMP;TEAM WORK;TECHNIQUE;AGGRESSION;MENTALITY;GK SKILLS"
        val attrs = (1..26).joinToString(";") { "80" }
        val csv = header + "\nDavid Raya;Arsenal;GOL;66;183;Direito;Spain;22;pes6-action9:2228;" + attrs

        val result = CsvRosterParser.parse(csv.byteInputStream())

        assertTrue(result.errors.isEmpty())
        assertEquals(1, result.players.size)
        val player = result.players.single()
        assertEquals("Arsenal", player.csvTeam)
        assertEquals("GOL", player.position)
        assertEquals("Direito", player.preferredFoot)
        assertEquals("pes6-action9:2228", player.externalPlayerId)
        assertEquals(26, player.attributesRaw?.split(",")?.size)
    }
}
