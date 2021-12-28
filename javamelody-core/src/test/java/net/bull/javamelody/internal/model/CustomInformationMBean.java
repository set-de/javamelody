package net.bull.javamelody.internal.model;

/**
 * Interface for an Stub-MBean in Tests.
 */
public interface CustomInformationMBean {

    /**
     * attribut transactionCount.
     *
     * @return int
     */
    int getTransactionCount();

    /**
     * attribut cacheMisses.
     *
     * @return long
     */
    long getCacheMisses();

    /**
     * attribut stringValue.
     *
     * @return string
     */
    String getStringValue();
}
