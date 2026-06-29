/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komponenta;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;


/**
 *
 * @author pc
 */
public class JMBGTest {
    
    private static final String VALID_MALE_BELGRADE = "0101990710156";

    private static final String VALID_FEMALE_BELGRADE = "1506985715020";

    private static final String VALID_MALE_SARAJEVO = "0103995171000";

    
    @Test
    public void testSetJmbg_validMale_doesNotThrow() {
        JMBG jmbg = new JMBG();
        jmbg.setJmbg(VALID_MALE_BELGRADE);
        assertEquals(VALID_MALE_BELGRADE, jmbg.getJmbg());
    }

    @Test
    public void testSetJmbg_validFemale_doesNotThrow() {
        JMBG jmbg = new JMBG();
        jmbg.setJmbg(VALID_FEMALE_BELGRADE);
        assertEquals(VALID_FEMALE_BELGRADE, jmbg.getJmbg());
    }


    @Test
    public void testGender_maleBBBUnder500_returnsMuski() {
        JMBG jmbg = new JMBG();
        jmbg.setJmbg(VALID_MALE_BELGRADE);
        assertEquals("Muški", jmbg.getPol());
    }

    @Test
    public void testGender_femaleBBB500orMore_returnsZenski() {
        JMBG jmbg = new JMBG();
        jmbg.setJmbg(VALID_FEMALE_BELGRADE);
        assertEquals("Ženski", jmbg.getPol());
    }


    @Test
    public void testRegion_71_returnsSerbia() {
        JMBG jmbg = new JMBG();
        jmbg.setJmbg(VALID_MALE_BELGRADE);
        assertEquals("Republika Srbija", jmbg.getDrzavaRodjenja());
    }

    @Test
    public void testRegion_71_returnsBeograd() {
        JMBG jmbg = new JMBG();
        jmbg.setJmbg(VALID_MALE_BELGRADE);
        assertEquals("Beograd", jmbg.getMestoRodjenja());
    }

    @Test
    public void testRegion_17_returnsBosniaAndHerzegovina() {
        JMBG jmbg = new JMBG();
        jmbg.setJmbg(VALID_MALE_SARAJEVO);
        assertEquals("Bosna i Hercegovina", jmbg.getDrzavaRodjenja());
    }

    @Test
    public void testRegion_17_returnsSarajevo() {
        JMBG jmbg = new JMBG();
        jmbg.setJmbg(VALID_MALE_SARAJEVO);
        assertEquals("Sarajevo", jmbg.getMestoRodjenja());
    }


    @Test(expected = IllegalArgumentException.class)
    public void testSetJmbg_null_throwsException() {
        new JMBG().setJmbg(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetJmbg_emptyString_throwsException() {
        new JMBG().setJmbg("");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetJmbg_tooShort_throwsException() {
        new JMBG().setJmbg("010199071015"); 
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetJmbg_tooLong_throwsException() {
        new JMBG().setJmbg("01019907101560"); 
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetJmbg_wrongChecksum_throwsException() {
        new JMBG().setJmbg("0101990710157");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetJmbg_invalidMonth_throwsException() {
        new JMBG().setJmbg("0113990710156");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetJmbg_invalidDayForApril_throwsException() {
        new JMBG().setJmbg("3104990710156");
    }


    @Test
    public void testDefaultState_jmbgIsEmptyString() {
        JMBG jmbg = new JMBG();
        assertEquals("", jmbg.getJmbg());
    }

    @Test
    public void testDefaultState_polIsEmptyString() {
        JMBG jmbg = new JMBG();
        assertEquals("", jmbg.getPol());
    }


    @Test
    public void testSetPolDirectly() {
        JMBG jmbg = new JMBG();
        jmbg.setPol("Muški");
        assertEquals("Muški", jmbg.getPol());
    }

    @Test
    public void testSetDrzavaRodjenjaDirectly() {
        JMBG jmbg = new JMBG();
        jmbg.setDrzavaRodjenja("Republika Srbija");
        assertEquals("Republika Srbija", jmbg.getDrzavaRodjenja());
    }

    @Test
    public void testSetMestoRodjenjaDirectly() {
        JMBG jmbg = new JMBG();
        jmbg.setMestoRodjenja("Beograd");
        assertEquals("Beograd", jmbg.getMestoRodjenja());
    }

    
}
