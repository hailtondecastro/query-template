package io.github.querytemplate;

/**
 * Enum used as a filter value to denote simply whether a query fragment should be
 * included or not, without providing any parameter value.
 * 
 * @deprecated This enum is deprecated and will be removed in a future version. 
 * Use {@link PropertyMapperConfig#onParticipatesNamed(AssignNamedParameter) onParticipatesNamed(null)}
 * and/or {@link PropertyMapperConfig#onParticipatesPositional(AssignPositionalParameter) onParticipatesPositional(null)}
 * to same effect of using this data type.
 */
@Deprecated
public enum FragmentInclusion {
    /**
     * The related fragment must be included.
     */
    INCLUDE,
    /**
     * The related fragment must not be included.
     */
    DO_NOT_INCLUDE
}
