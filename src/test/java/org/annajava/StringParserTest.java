package org.annajava;

import org.junit.Assert;
import org.junit.Test;

public class StringParserTest {
    StringParser s = new StringParser();

    @Test
    public void testCountWords(){
        Assert.assertEquals(3, s.countWords("aaa bb cc"));
        Assert.assertEquals(3, s.countWords("aaa    bb    cc"));
        Assert.assertEquals(4, s.countWords("aaa\ssbb\tttcc\nn"));
        Assert.assertEquals(5, s.countWords("hh aaa\sssbb\tttccc\nnn"));
        Assert.assertEquals(0, s.countWords(""));
        Assert.assertEquals(0, s.countWords(null));
    }

    @Test
    public void testSanitizeString(){
        Assert.assertEquals("aaabbcc", s.sanitizeString("aaa bb cc", null));
        Assert.assertEquals("aaa bb cc", s.sanitizeString("aaa bb cc", " "));
        Assert.assertEquals("aaa-bb-cc", s.sanitizeString("aaa bb cc", "-"));

        Assert.assertEquals("aaabbcc", s.sanitizeString("aaa    bb    cc", null));
        Assert.assertEquals("aaa bb cc", s.sanitizeString("aaa    bb    cc", " "));
        Assert.assertEquals("aaa-bb-cc", s.sanitizeString("aaa    bb    cc", "-"));

        Assert.assertEquals("aaasbbttccn", s.sanitizeString("aaa\ssbb\tttcc\nn", null));
        Assert.assertEquals("aaa sbb ttcc n", s.sanitizeString("aaa\ssbb\tttcc\nn", " "));
        Assert.assertEquals("aaa-sbb-ttcc-n", s.sanitizeString("aaa\ssbb\tttcc\nn", "-"));

        Assert.assertEquals("", s.sanitizeString(null, null));
        Assert.assertEquals("", s.sanitizeString(null, " "));

        Assert.assertEquals("", s.sanitizeString("", null));
        Assert.assertEquals("", s.sanitizeString("", " "));
    }

    @Test
    public void testCountChars(){
        Assert.assertEquals(7, s.countChars("aaa bb cc"));
        Assert.assertEquals(7, s.countChars("aaa    bb    cc"));
        Assert.assertEquals(11, s.countChars("aaa\ssbb\tttcc\nn"));
        Assert.assertEquals(16, s.countChars("hh aaa\sssbb\tttccc\nnn"));
        Assert.assertEquals(0, s.countChars(""));
        Assert.assertEquals(0, s.countChars(null));
    }
}
