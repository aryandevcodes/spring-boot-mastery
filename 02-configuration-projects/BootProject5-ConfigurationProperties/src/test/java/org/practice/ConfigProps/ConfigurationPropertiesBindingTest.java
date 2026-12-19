package org.practice.ConfigProps;

import org.practice.ConfigProps.beans.Company;
import org.practice.ConfigProps.beans.Company1;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class ConfigurationPropertiesBindingTest {

    @Autowired
    private Company company;

    @Autowired
    private Company1 company1;

    @Test
    void valueAnnotationResolvesCompanyProperties() {
        assertThat(company.toString())
                .contains("name='GlobalTech'")
                .contains("type='IT'")
                .contains("Location='Patna_Bihar'");
    }

    @Test
    void configurationPropertiesBindsPrefixAndPreservesFieldDefault() {
        assertThat(company1.getName()).isEqualTo("GlobalTech");
        assertThat(company1.getType()).isEqualTo("IT");
        assertThat(company1.getDefault1()).isEqualTo("Default => Patna");
    }
}
