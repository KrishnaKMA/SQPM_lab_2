package com.ontariotechu.sofe3980U;

import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.junit.runner.RunWith;

import org.junit.*;
import org.junit.runner.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.boot.test.context.*;
import org.springframework.boot.test.mock.mockito.*;
import org.springframework.test.context.junit4.*;

import static org.hamcrest.Matchers.containsString;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.BDDMockito.*;

@RunWith(SpringRunner.class)
@WebMvcTest(BinaryController.class)
public class BinaryControllerTest {

    @Autowired
    private MockMvc mvc;


    @Test
    public void getDefault() throws Exception {
        this.mvc.perform(get("/"))//.andDo(print())
            .andExpect(status().isOk())
            .andExpect(view().name("calculator"))
			.andExpect(model().attribute("operand1", ""))
			.andExpect(model().attribute("operand1Focused", false));
    }

	    @Test
    public void getParameter() throws Exception {
        this.mvc.perform(get("/").param("operand1","111"))
            .andExpect(status().isOk())
            .andExpect(view().name("calculator"))
			.andExpect(model().attribute("operand1", "111"))
			.andExpect(model().attribute("operand1Focused", true));
    }
	@Test
	    public void postParameter() throws Exception {
        this.mvc.perform(post("/").param("operand1","111").param("operator","+").param("operand2","111"))//.andDo(print())
            .andExpect(status().isOk())
            .andExpect(view().name("result"))
			.andExpect(model().attribute("result", "1110"))
			.andExpect(model().attribute("operand1", "111"));
    }

	@Test
	public void postAddition() throws Exception {
		this.mvc.perform(post("/").param("operand1","1010").param("operator","+").param("operand2","11"))
			.andExpect(status().isOk())
			.andExpect(view().name("result"))
			.andExpect(model().attribute("result", "1101"))
			.andExpect(model().attribute("operand1", "1010"));
	}

	@Test
	public void postAdditionWithZero() throws Exception {
		this.mvc.perform(post("/").param("operand1","1100").param("operator","+").param("operand2","0"))
			.andExpect(status().isOk())
			.andExpect(view().name("result"))
			.andExpect(model().attribute("result", "1100"));
	}

	@Test
	public void postAdditionWithCarry() throws Exception {
		this.mvc.perform(post("/").param("operand1","1111").param("operator","+").param("operand2","1"))
			.andExpect(status().isOk())
			.andExpect(view().name("result"))
			.andExpect(model().attribute("result", "10000"));
	}

	@Test
	public void postMultiply() throws Exception {
		this.mvc.perform(post("/").param("operand1","110").param("operator","*").param("operand2","10"))
			.andExpect(status().isOk())
			.andExpect(view().name("result"))
			.andExpect(model().attribute("result", "1100"))
			.andExpect(model().attribute("operand1", "110"));
	}

	@Test
	public void postMultiplyWithZero() throws Exception {
		this.mvc.perform(post("/").param("operand1","1010").param("operator","*").param("operand2","0"))
			.andExpect(status().isOk())
			.andExpect(view().name("result"))
			.andExpect(model().attribute("result", "0"));
	}

	@Test
	public void postMultiplyWithOne() throws Exception {
		this.mvc.perform(post("/").param("operand1","1011").param("operator","*").param("operand2","1"))
			.andExpect(status().isOk())
			.andExpect(view().name("result"))
			.andExpect(model().attribute("result", "1011"));
	}

	@Test
	public void postMultiplyLarger() throws Exception {
		this.mvc.perform(post("/").param("operand1","101").param("operator","*").param("operand2","11"))
			.andExpect(status().isOk())
			.andExpect(view().name("result"))
			.andExpect(model().attribute("result", "1111"));
	}

	@Test
	public void postAnd() throws Exception {
		this.mvc.perform(post("/").param("operand1","1010").param("operator","&").param("operand2","1100"))
			.andExpect(status().isOk())
			.andExpect(view().name("result"))
			.andExpect(model().attribute("result", "1000"))
			.andExpect(model().attribute("operand1", "1010"));
	}

	@Test
	public void postAndWithZero() throws Exception {
		this.mvc.perform(post("/").param("operand1","1111").param("operator","&").param("operand2","0"))
			.andExpect(status().isOk())
			.andExpect(view().name("result"))
			.andExpect(model().attribute("result", "0"));
	}

	@Test
	public void postAndSameValue() throws Exception {
		this.mvc.perform(post("/").param("operand1","1010").param("operator","&").param("operand2","1010"))
			.andExpect(status().isOk())
			.andExpect(view().name("result"))
			.andExpect(model().attribute("result", "1010"));
	}

	@Test
	public void postAndDifferentLengths() throws Exception {
		this.mvc.perform(post("/").param("operand1","11011").param("operator","&").param("operand2","101"))
			.andExpect(status().isOk())
			.andExpect(view().name("result"))
			.andExpect(model().attribute("result", "1"));
	}

	@Test
	public void postOr() throws Exception {
		this.mvc.perform(post("/").param("operand1","1010").param("operator","|").param("operand2","1100"))
			.andExpect(status().isOk())
			.andExpect(view().name("result"))
			.andExpect(model().attribute("result", "1110"))
			.andExpect(model().attribute("operand1", "1010"));
	}

	@Test
	public void postOrWithZero() throws Exception {
		this.mvc.perform(post("/").param("operand1","1101").param("operator","|").param("operand2","0"))
			.andExpect(status().isOk())
			.andExpect(view().name("result"))
			.andExpect(model().attribute("result", "1101"));
	}

	@Test
	public void postOrSameValue() throws Exception {
		this.mvc.perform(post("/").param("operand1","1010").param("operator","|").param("operand2","1010"))
			.andExpect(status().isOk())
			.andExpect(view().name("result"))
			.andExpect(model().attribute("result", "1010"));
	}

	@Test
	public void postOrDifferentLengths() throws Exception {
		this.mvc.perform(post("/").param("operand1","10000").param("operator","|").param("operand2","111"))
			.andExpect(status().isOk())
			.andExpect(view().name("result"))
			.andExpect(model().attribute("result", "10111"));
	}

	@Test
	public void postInvalidOperator() throws Exception {
		this.mvc.perform(post("/").param("operand1","111").param("operator","-").param("operand2","111"))
			.andExpect(status().isOk())
			.andExpect(view().name("Error"));
	}

}
