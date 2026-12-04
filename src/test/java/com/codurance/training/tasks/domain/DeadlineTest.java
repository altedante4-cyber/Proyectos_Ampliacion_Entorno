package com.codurance.training.tasks.domain;

import org.junit.Test;

import java.time.LocalDate;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.lessThan;

public final class DeadlineTest {

    @Test
    public void parses_an_iso_date() {
        assertThat(new Deadline("2026-12-04").toString(), is("2026-12-04"));
    }

    @Test(expected = InvalidDeadlineException.class)
    public void rejects_a_date_with_an_invalid_format() {
        new Deadline("04/12/2026");
    }

    @Test(expected = InvalidDeadlineException.class)
    public void rejects_an_impossible_date() {
        new Deadline("2026-02-30");
    }

    @Test
    public void knows_when_it_is_on_a_given_day() {
        Deadline deadline = new Deadline(LocalDate.of(2026, 12, 4));

        assertThat(deadline.isOn(LocalDate.of(2026, 12, 4)), is(true));
        assertThat(deadline.isOn(LocalDate.of(2026, 12, 5)), is(false));
    }

    @Test
    public void compares_chronologically() {
        Deadline earlier = new Deadline(LocalDate.of(2026, 12, 4));
        Deadline later = new Deadline(LocalDate.of(2026, 12, 5));

        assertThat(earlier.compareTo(later), is(lessThan(0)));
    }

    @Test
    public void compares_by_value() {
        assertThat(new Deadline("2026-12-04").equals(new Deadline("2026-12-04")), is(true));
    }
}
