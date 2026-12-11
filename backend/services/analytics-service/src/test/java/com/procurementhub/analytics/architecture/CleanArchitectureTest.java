package com.procurementhub.analytics.architecture;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

@AnalyzeClasses(packages = "com.procurementhub.analytics", importOptions = ImportOption.DoNotIncludeTests.class)
public class CleanArchitectureTest {

    @ArchTest
    static final ArchRule domainMustNotDependOnSpringOrInfrastructure =
            noClasses().that().resideInAPackage("..domain..")
                    .should().dependOnClassesThat().resideInAnyPackage(
                            "org.springframework..",
                            "jakarta.persistence..",
                            "..application..",
                            "..infrastructure..",
                            "..presentation.."
                    ).allowEmptyShould(true);
}
