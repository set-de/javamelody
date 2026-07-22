package net.bull.javamelody.internal.model;

public final class CustomInformation implements CustomInformationMBean {

    private int transactionCount = 0;
    private int cacheMisses = 0;
    private String stringValue = "";

    public void setTransactionCount(int transactionCount) {
        this.transactionCount = transactionCount;
    }

    @Override
    public int getTransactionCount() {
        return transactionCount;
    }

    public void setCacheMisses(int cacheMisses) {
        this.cacheMisses = cacheMisses;
    }

    @Override
    public long getCacheMisses() {
        return cacheMisses;
    }

    public void setStringValue(String stringValue) {
        this.stringValue = stringValue;
    }

    @Override
    public String getStringValue() {
        return stringValue;
    }

}
