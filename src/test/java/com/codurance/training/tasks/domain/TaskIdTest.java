package com.codurance.training.tasks.domain;

import org.junit.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class TaskIdTest {

    @Test
    public void accepts_alphanumeric_ids() {
        assertThat(new TaskId("abc123").toString(), is("abc123"));
        assertThat(new TaskId("1").toString(), is("1"));
    }

    @Test(expected = InvalidTaskIdException.class)
    public void rejects_ids_with_spaces() {
        new TaskId("a b");
    }

    @Test(expected = InvalidTaskIdException.class)
    public void rejects_ids_with_special_characters() {
        new TaskId("a-b");
    }

    @Test(expected = InvalidTaskIdException.class)
    public void rejects_empty_ids() {
        new TaskId("");
    }

    @Test(expected = InvalidTaskIdException.class)
    public void rejects_null_ids() {
        new TaskId(null);
    }

    @Test
    public void compares_by_value() {
        assertThat(new TaskId("abc").equals(new TaskId("abc")), is(true));
        assertThat(new TaskId("abc").equals(new TaskId("abd")), is(false));
        assertThat(new TaskId("abc").hashCode(), is(new TaskId("abc").hashCode()));
    }
}
