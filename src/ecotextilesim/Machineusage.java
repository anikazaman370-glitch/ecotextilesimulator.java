package ecotextilesim;

public class Machineusage {
    private String machineName;
    private String machineType;
    private int energyUsed;
    private int waterUsed;
    private int dyeUsed;

    public Machineusage(String machineName, String machineType, int energyUsed, int waterUsed, int dyeUsed) {
        this.machineName = machineName;
        this.machineType = machineType;
        this.energyUsed = energyUsed;
        this.waterUsed = waterUsed;
        this.dyeUsed = dyeUsed;
    }

    public String getMachineName() { return machineName; }
    public String getMachineType() { return machineType; }
    public int getEnergyUsed() { return energyUsed; }
    public int getWaterUsed() { return waterUsed; }
    public int getDyeUsed() { return dyeUsed; }
}