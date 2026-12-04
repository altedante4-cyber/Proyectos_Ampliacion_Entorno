package com.codurance.training.tasks.domain;

import org.junit.Test;

import java.time.LocalDate;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.lessThan;

public final class CreationDateTest {

    @Test
    public void renders_its_date_as_iso() {
        assertThat(new CreationDate(LocalDate.of(2026, 12, 4)).toString(), is("2026-12-04"));
    }

    @Test
    public void compares_chronologically() {
        CreationDate earlier = new CreationDate(LocalDate.of(2026, 12, 3));
        CreationDate later = new CreationDate(LocalDate.of(2026, 12, 4));

        assertThat(earlier.compareTo(later), is(lessThan(0)));
    }

    @Test
    public void compares_by_value() {
        assertThat(
                new CreationDate(LocalDate.of(2026, 12, 4)).equals(new CreationDate(LocalDate.of(2026, 12, 4))),
                is(true));
    }
}
