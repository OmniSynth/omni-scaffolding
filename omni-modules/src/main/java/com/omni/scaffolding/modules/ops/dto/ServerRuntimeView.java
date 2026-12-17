package com.omni.scaffolding.modules.ops.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 当前运行环境全量快照。
 */
public class ServerRuntimeView {
    /**
     * 应用信息。
     */
    private AppInfo app = new AppInfo();
    /**
     * JVM 信息。
     */
    private JvmInfo jvm = new JvmInfo();
    /**
     * 内存信息。
     */
    private MemoryInfo memory = new MemoryInfo();
    /**
     * 操作系统信息。
     */
    private OsInfo os = new OsInfo();
    /**
     * 磁盘列表。
     */
    private List<DiskInfo> disks = new ArrayList<>();
    /**
     * 数据源连接池信息。
     */
    private DataSourceInfo dataSource = new DataSourceInfo();
    /**
     * Redis 运行时信息。
     */
    private RedisRuntimeInfo redis = new RedisRuntimeInfo();
    /**
     * 系统属性（敏感项已脱敏）。
     */
    private Map<String, String> systemProperties = new LinkedHashMap<>();
    /**
     * 环境变量（敏感项已脱敏）。
     */
    private Map<String, String> environment = new LinkedHashMap<>();
    /**
     * 采集时间。
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    private Instant collectedAt;


    /**
     * 应用基本信息。
     */
    public static class AppInfo {
        /**
         * 应用名称。
         */
        private String name;
        /**
         * 应用版本。
         */
        private String version;
        /**
         * 激活的 Spring Profile。
         */
        private List<String> activeProfiles = new ArrayList<>();
        /**
         * 进程启动时间。
         */
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
        private Instant startTime;
        /**
         * 已运行时长（毫秒）。
         */
        private Long uptimeMs;
        /**
         * JAVA_HOME。
         */
        private String javaHome;
        /**
         * 工作目录。
         */
        private String userDir;
        /**
         * 用户时区。
         */
        private String userTimezone;
        /**
         * 文件编码。
         */
        private String fileEncoding;
        /**
         * 是否启用虚拟线程。
         */
        private Boolean virtualThreadsEnabled;

        /** 无参构造，供反序列化使用。 */
        public AppInfo() {
        }

        /**
         * 应用名称。
         */
        public String getName() {
            return this.name;
        }

        /**
         * 应用版本。
         */
        public String getVersion() {
            return this.version;
        }

        /**
         * 激活的 Spring Profile。
         */
        public List<String> getActiveProfiles() {
            return this.activeProfiles;
        }

        /**
         * 进程启动时间。
         */
        public Instant getStartTime() {
            return this.startTime;
        }

        /**
         * 已运行时长（毫秒）。
         */
        public Long getUptimeMs() {
            return this.uptimeMs;
        }

        /**
         * JAVA_HOME。
         */
        public String getJavaHome() {
            return this.javaHome;
        }

        /**
         * 工作目录。
         */
        public String getUserDir() {
            return this.userDir;
        }

        /**
         * 用户时区。
         */
        public String getUserTimezone() {
            return this.userTimezone;
        }

        /**
         * 文件编码。
         */
        public String getFileEncoding() {
            return this.fileEncoding;
        }

        /**
         * 是否启用虚拟线程。
         */
        public Boolean getVirtualThreadsEnabled() {
            return this.virtualThreadsEnabled;
        }

        /**
         * 应用名称。
         */
        public void setName(final String name) {
            this.name = name;
        }

        /**
         * 应用版本。
         */
        public void setVersion(final String version) {
            this.version = version;
        }

        /**
         * 激活的 Spring Profile。
         */
        public void setActiveProfiles(final List<String> activeProfiles) {
            this.activeProfiles = activeProfiles;
        }

        /**
         * 进程启动时间。
         */
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
        public void setStartTime(final Instant startTime) {
            this.startTime = startTime;
        }

        /**
         * 已运行时长（毫秒）。
         */
        public void setUptimeMs(final Long uptimeMs) {
            this.uptimeMs = uptimeMs;
        }

        /**
         * JAVA_HOME。
         */
        public void setJavaHome(final String javaHome) {
            this.javaHome = javaHome;
        }

        /**
         * 工作目录。
         */
        public void setUserDir(final String userDir) {
            this.userDir = userDir;
        }

        /**
         * 用户时区。
         */
        public void setUserTimezone(final String userTimezone) {
            this.userTimezone = userTimezone;
        }

        /**
         * 文件编码。
         */
        public void setFileEncoding(final String fileEncoding) {
            this.fileEncoding = fileEncoding;
        }

        /**
         * 是否启用虚拟线程。
         */
        public void setVirtualThreadsEnabled(final Boolean virtualThreadsEnabled) {
            this.virtualThreadsEnabled = virtualThreadsEnabled;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof ServerRuntimeView.AppInfo)) return false;
            final ServerRuntimeView.AppInfo other = (ServerRuntimeView.AppInfo) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            final java.lang.Object this$uptimeMs = this.getUptimeMs();
            final java.lang.Object other$uptimeMs = other.getUptimeMs();
            if (this$uptimeMs == null ? other$uptimeMs != null : !this$uptimeMs.equals(other$uptimeMs)) return false;
            final java.lang.Object this$virtualThreadsEnabled = this.getVirtualThreadsEnabled();
            final java.lang.Object other$virtualThreadsEnabled = other.getVirtualThreadsEnabled();
            if (this$virtualThreadsEnabled == null ? other$virtualThreadsEnabled != null : !this$virtualThreadsEnabled.equals(other$virtualThreadsEnabled)) return false;
            final java.lang.Object this$name = this.getName();
            final java.lang.Object other$name = other.getName();
            if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
            final java.lang.Object this$version = this.getVersion();
            final java.lang.Object other$version = other.getVersion();
            if (this$version == null ? other$version != null : !this$version.equals(other$version)) return false;
            final java.lang.Object this$activeProfiles = this.getActiveProfiles();
            final java.lang.Object other$activeProfiles = other.getActiveProfiles();
            if (this$activeProfiles == null ? other$activeProfiles != null : !this$activeProfiles.equals(other$activeProfiles)) return false;
            final java.lang.Object this$startTime = this.getStartTime();
            final java.lang.Object other$startTime = other.getStartTime();
            if (this$startTime == null ? other$startTime != null : !this$startTime.equals(other$startTime)) return false;
            final java.lang.Object this$javaHome = this.getJavaHome();
            final java.lang.Object other$javaHome = other.getJavaHome();
            if (this$javaHome == null ? other$javaHome != null : !this$javaHome.equals(other$javaHome)) return false;
            final java.lang.Object this$userDir = this.getUserDir();
            final java.lang.Object other$userDir = other.getUserDir();
            if (this$userDir == null ? other$userDir != null : !this$userDir.equals(other$userDir)) return false;
            final java.lang.Object this$userTimezone = this.getUserTimezone();
            final java.lang.Object other$userTimezone = other.getUserTimezone();
            if (this$userTimezone == null ? other$userTimezone != null : !this$userTimezone.equals(other$userTimezone)) return false;
            final java.lang.Object this$fileEncoding = this.getFileEncoding();
            final java.lang.Object other$fileEncoding = other.getFileEncoding();
            if (this$fileEncoding == null ? other$fileEncoding != null : !this$fileEncoding.equals(other$fileEncoding)) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof ServerRuntimeView.AppInfo;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final java.lang.Object $uptimeMs = this.getUptimeMs();
            result = result * PRIME + ($uptimeMs == null ? 43 : $uptimeMs.hashCode());
            final java.lang.Object $virtualThreadsEnabled = this.getVirtualThreadsEnabled();
            result = result * PRIME + ($virtualThreadsEnabled == null ? 43 : $virtualThreadsEnabled.hashCode());
            final java.lang.Object $name = this.getName();
            result = result * PRIME + ($name == null ? 43 : $name.hashCode());
            final java.lang.Object $version = this.getVersion();
            result = result * PRIME + ($version == null ? 43 : $version.hashCode());
            final java.lang.Object $activeProfiles = this.getActiveProfiles();
            result = result * PRIME + ($activeProfiles == null ? 43 : $activeProfiles.hashCode());
            final java.lang.Object $startTime = this.getStartTime();
            result = result * PRIME + ($startTime == null ? 43 : $startTime.hashCode());
            final java.lang.Object $javaHome = this.getJavaHome();
            result = result * PRIME + ($javaHome == null ? 43 : $javaHome.hashCode());
            final java.lang.Object $userDir = this.getUserDir();
            result = result * PRIME + ($userDir == null ? 43 : $userDir.hashCode());
            final java.lang.Object $userTimezone = this.getUserTimezone();
            result = result * PRIME + ($userTimezone == null ? 43 : $userTimezone.hashCode());
            final java.lang.Object $fileEncoding = this.getFileEncoding();
            result = result * PRIME + ($fileEncoding == null ? 43 : $fileEncoding.hashCode());
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "ServerRuntimeView.AppInfo(name=" + this.getName() + ", version=" + this.getVersion() + ", activeProfiles=" + this.getActiveProfiles() + ", startTime=" + this.getStartTime() + ", uptimeMs=" + this.getUptimeMs() + ", javaHome=" + this.getJavaHome() + ", userDir=" + this.getUserDir() + ", userTimezone=" + this.getUserTimezone() + ", fileEncoding=" + this.getFileEncoding() + ", virtualThreadsEnabled=" + this.getVirtualThreadsEnabled() + ")";
        }
    }


    /**
     * JVM 运行时信息。
     */
    public static class JvmInfo {
        /**
         * 虚拟机名称。
         */
        private String name;
        /**
         * Java 版本。
         */
        private String version;
        /**
         * 厂商。
         */
        private String vendor;
        /**
         * 运行时名称。
         */
        private String runtimeName;
        /**
         * VM 名称。
         */
        private String vmName;
        /**
         * 进程 ID。
         */
        private String pid;
        /**
         * JVM 启动参数。
         */
        private List<String> inputArguments = new ArrayList<>();
        /**
         * 可用处理器数。
         */
        private Integer availableProcessors;
        /**
         * 当前线程数。
         */
        private Long threadCount;
        /**
         * 峰值线程数。
         */
        private Long peakThreadCount;
        /**
         * 守护线程数。
         */
        private Long daemonThreadCount;
        /**
         * 已加载类数。
         */
        private Long loadedClassCount;
        /**
         * 已卸载类数。
         */
        private Long unloadedClassCount;
        /**
         * 进程 CPU 使用率（%）。
         */
        private Double processCpuLoad;
        /**
         * 系统 CPU 使用率（%）。
         */
        private Double systemCpuLoad;

        /** 无参构造，供反序列化使用。 */
        public JvmInfo() {
        }

        /**
         * 虚拟机名称。
         */
        public String getName() {
            return this.name;
        }

        /**
         * Java 版本。
         */
        public String getVersion() {
            return this.version;
        }

        /**
         * 厂商。
         */
        public String getVendor() {
            return this.vendor;
        }

        /**
         * 运行时名称。
         */
        public String getRuntimeName() {
            return this.runtimeName;
        }

        /**
         * VM 名称。
         */
        public String getVmName() {
            return this.vmName;
        }

        /**
         * 进程 ID。
         */
        public String getPid() {
            return this.pid;
        }

        /**
         * JVM 启动参数。
         */
        public List<String> getInputArguments() {
            return this.inputArguments;
        }

        /**
         * 可用处理器数。
         */
        public Integer getAvailableProcessors() {
            return this.availableProcessors;
        }

        /**
         * 当前线程数。
         */
        public Long getThreadCount() {
            return this.threadCount;
        }

        /**
         * 峰值线程数。
         */
        public Long getPeakThreadCount() {
            return this.peakThreadCount;
        }

        /**
         * 守护线程数。
         */
        public Long getDaemonThreadCount() {
            return this.daemonThreadCount;
        }

        /**
         * 已加载类数。
         */
        public Long getLoadedClassCount() {
            return this.loadedClassCount;
        }

        /**
         * 已卸载类数。
         */
        public Long getUnloadedClassCount() {
            return this.unloadedClassCount;
        }

        /**
         * 进程 CPU 使用率（%）。
         */
        public Double getProcessCpuLoad() {
            return this.processCpuLoad;
        }

        /**
         * 系统 CPU 使用率（%）。
         */
        public Double getSystemCpuLoad() {
            return this.systemCpuLoad;
        }

        /**
         * 虚拟机名称。
         */
        public void setName(final String name) {
            this.name = name;
        }

        /**
         * Java 版本。
         */
        public void setVersion(final String version) {
            this.version = version;
        }

        /**
         * 厂商。
         */
        public void setVendor(final String vendor) {
            this.vendor = vendor;
        }

        /**
         * 运行时名称。
         */
        public void setRuntimeName(final String runtimeName) {
            this.runtimeName = runtimeName;
        }

        /**
         * VM 名称。
         */
        public void setVmName(final String vmName) {
            this.vmName = vmName;
        }

        /**
         * 进程 ID。
         */
        public void setPid(final String pid) {
            this.pid = pid;
        }

        /**
         * JVM 启动参数。
         */
        public void setInputArguments(final List<String> inputArguments) {
            this.inputArguments = inputArguments;
        }

        /**
         * 可用处理器数。
         */
        public void setAvailableProcessors(final Integer availableProcessors) {
            this.availableProcessors = availableProcessors;
        }

        /**
         * 当前线程数。
         */
        public void setThreadCount(final Long threadCount) {
            this.threadCount = threadCount;
        }

        /**
         * 峰值线程数。
         */
        public void setPeakThreadCount(final Long peakThreadCount) {
            this.peakThreadCount = peakThreadCount;
        }

        /**
         * 守护线程数。
         */
        public void setDaemonThreadCount(final Long daemonThreadCount) {
            this.daemonThreadCount = daemonThreadCount;
        }

        /**
         * 已加载类数。
         */
        public void setLoadedClassCount(final Long loadedClassCount) {
            this.loadedClassCount = loadedClassCount;
        }

        /**
         * 已卸载类数。
         */
        public void setUnloadedClassCount(final Long unloadedClassCount) {
            this.unloadedClassCount = unloadedClassCount;
        }

        /**
         * 进程 CPU 使用率（%）。
         */
        public void setProcessCpuLoad(final Double processCpuLoad) {
            this.processCpuLoad = processCpuLoad;
        }

        /**
         * 系统 CPU 使用率（%）。
         */
        public void setSystemCpuLoad(final Double systemCpuLoad) {
            this.systemCpuLoad = systemCpuLoad;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof ServerRuntimeView.JvmInfo)) return false;
            final ServerRuntimeView.JvmInfo other = (ServerRuntimeView.JvmInfo) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            final java.lang.Object this$availableProcessors = this.getAvailableProcessors();
            final java.lang.Object other$availableProcessors = other.getAvailableProcessors();
            if (this$availableProcessors == null ? other$availableProcessors != null : !this$availableProcessors.equals(other$availableProcessors)) return false;
            final java.lang.Object this$threadCount = this.getThreadCount();
            final java.lang.Object other$threadCount = other.getThreadCount();
            if (this$threadCount == null ? other$threadCount != null : !this$threadCount.equals(other$threadCount)) return false;
            final java.lang.Object this$peakThreadCount = this.getPeakThreadCount();
            final java.lang.Object other$peakThreadCount = other.getPeakThreadCount();
            if (this$peakThreadCount == null ? other$peakThreadCount != null : !this$peakThreadCount.equals(other$peakThreadCount)) return false;
            final java.lang.Object this$daemonThreadCount = this.getDaemonThreadCount();
            final java.lang.Object other$daemonThreadCount = other.getDaemonThreadCount();
            if (this$daemonThreadCount == null ? other$daemonThreadCount != null : !this$daemonThreadCount.equals(other$daemonThreadCount)) return false;
            final java.lang.Object this$loadedClassCount = this.getLoadedClassCount();
            final java.lang.Object other$loadedClassCount = other.getLoadedClassCount();
            if (this$loadedClassCount == null ? other$loadedClassCount != null : !this$loadedClassCount.equals(other$loadedClassCount)) return false;
            final java.lang.Object this$unloadedClassCount = this.getUnloadedClassCount();
            final java.lang.Object other$unloadedClassCount = other.getUnloadedClassCount();
            if (this$unloadedClassCount == null ? other$unloadedClassCount != null : !this$unloadedClassCount.equals(other$unloadedClassCount)) return false;
            final java.lang.Object this$processCpuLoad = this.getProcessCpuLoad();
            final java.lang.Object other$processCpuLoad = other.getProcessCpuLoad();
            if (this$processCpuLoad == null ? other$processCpuLoad != null : !this$processCpuLoad.equals(other$processCpuLoad)) return false;
            final java.lang.Object this$systemCpuLoad = this.getSystemCpuLoad();
            final java.lang.Object other$systemCpuLoad = other.getSystemCpuLoad();
            if (this$systemCpuLoad == null ? other$systemCpuLoad != null : !this$systemCpuLoad.equals(other$systemCpuLoad)) return false;
            final java.lang.Object this$name = this.getName();
            final java.lang.Object other$name = other.getName();
            if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
            final java.lang.Object this$version = this.getVersion();
            final java.lang.Object other$version = other.getVersion();
            if (this$version == null ? other$version != null : !this$version.equals(other$version)) return false;
            final java.lang.Object this$vendor = this.getVendor();
            final java.lang.Object other$vendor = other.getVendor();
            if (this$vendor == null ? other$vendor != null : !this$vendor.equals(other$vendor)) return false;
            final java.lang.Object this$runtimeName = this.getRuntimeName();
            final java.lang.Object other$runtimeName = other.getRuntimeName();
            if (this$runtimeName == null ? other$runtimeName != null : !this$runtimeName.equals(other$runtimeName)) return false;
            final java.lang.Object this$vmName = this.getVmName();
            final java.lang.Object other$vmName = other.getVmName();
            if (this$vmName == null ? other$vmName != null : !this$vmName.equals(other$vmName)) return false;
            final java.lang.Object this$pid = this.getPid();
            final java.lang.Object other$pid = other.getPid();
            if (this$pid == null ? other$pid != null : !this$pid.equals(other$pid)) return false;
            final java.lang.Object this$inputArguments = this.getInputArguments();
            final java.lang.Object other$inputArguments = other.getInputArguments();
            if (this$inputArguments == null ? other$inputArguments != null : !this$inputArguments.equals(other$inputArguments)) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof ServerRuntimeView.JvmInfo;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final java.lang.Object $availableProcessors = this.getAvailableProcessors();
            result = result * PRIME + ($availableProcessors == null ? 43 : $availableProcessors.hashCode());
            final java.lang.Object $threadCount = this.getThreadCount();
            result = result * PRIME + ($threadCount == null ? 43 : $threadCount.hashCode());
            final java.lang.Object $peakThreadCount = this.getPeakThreadCount();
            result = result * PRIME + ($peakThreadCount == null ? 43 : $peakThreadCount.hashCode());
            final java.lang.Object $daemonThreadCount = this.getDaemonThreadCount();
            result = result * PRIME + ($daemonThreadCount == null ? 43 : $daemonThreadCount.hashCode());
            final java.lang.Object $loadedClassCount = this.getLoadedClassCount();
            result = result * PRIME + ($loadedClassCount == null ? 43 : $loadedClassCount.hashCode());
            final java.lang.Object $unloadedClassCount = this.getUnloadedClassCount();
            result = result * PRIME + ($unloadedClassCount == null ? 43 : $unloadedClassCount.hashCode());
            final java.lang.Object $processCpuLoad = this.getProcessCpuLoad();
            result = result * PRIME + ($processCpuLoad == null ? 43 : $processCpuLoad.hashCode());
            final java.lang.Object $systemCpuLoad = this.getSystemCpuLoad();
            result = result * PRIME + ($systemCpuLoad == null ? 43 : $systemCpuLoad.hashCode());
            final java.lang.Object $name = this.getName();
            result = result * PRIME + ($name == null ? 43 : $name.hashCode());
            final java.lang.Object $version = this.getVersion();
            result = result * PRIME + ($version == null ? 43 : $version.hashCode());
            final java.lang.Object $vendor = this.getVendor();
            result = result * PRIME + ($vendor == null ? 43 : $vendor.hashCode());
            final java.lang.Object $runtimeName = this.getRuntimeName();
            result = result * PRIME + ($runtimeName == null ? 43 : $runtimeName.hashCode());
            final java.lang.Object $vmName = this.getVmName();
            result = result * PRIME + ($vmName == null ? 43 : $vmName.hashCode());
            final java.lang.Object $pid = this.getPid();
            result = result * PRIME + ($pid == null ? 43 : $pid.hashCode());
            final java.lang.Object $inputArguments = this.getInputArguments();
            result = result * PRIME + ($inputArguments == null ? 43 : $inputArguments.hashCode());
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "ServerRuntimeView.JvmInfo(name=" + this.getName() + ", version=" + this.getVersion() + ", vendor=" + this.getVendor() + ", runtimeName=" + this.getRuntimeName() + ", vmName=" + this.getVmName() + ", pid=" + this.getPid() + ", inputArguments=" + this.getInputArguments() + ", availableProcessors=" + this.getAvailableProcessors() + ", threadCount=" + this.getThreadCount() + ", peakThreadCount=" + this.getPeakThreadCount() + ", daemonThreadCount=" + this.getDaemonThreadCount() + ", loadedClassCount=" + this.getLoadedClassCount() + ", unloadedClassCount=" + this.getUnloadedClassCount() + ", processCpuLoad=" + this.getProcessCpuLoad() + ", systemCpuLoad=" + this.getSystemCpuLoad() + ")";
        }
    }


    /**
     * 内存使用情况。
     */
    public static class MemoryInfo {
        /**
         * 堆初始大小（字节）。
         */
        private Long heapInit;
        /**
         * 堆已用（字节）。
         */
        private Long heapUsed;
        /**
         * 堆已提交（字节）。
         */
        private Long heapCommitted;
        /**
         * 堆最大值（字节）。
         */
        private Long heapMax;
        /**
         * 非堆初始大小（字节）。
         */
        private Long nonHeapInit;
        /**
         * 非堆已用（字节）。
         */
        private Long nonHeapUsed;
        /**
         * 非堆已提交（字节）。
         */
        private Long nonHeapCommitted;
        /**
         * 非堆最大值（字节）。
         */
        private Long nonHeapMax;
        /**
         * Runtime 空闲内存（字节）。
         */
        private Long freeMemory;
        /**
         * Runtime 总内存（字节）。
         */
        private Long totalMemory;
        /**
         * Runtime 最大内存（字节）。
         */
        private Long maxMemory;

        /** 无参构造，供反序列化使用。 */
        public MemoryInfo() {
        }

        /**
         * 堆初始大小（字节）。
         */
        public Long getHeapInit() {
            return this.heapInit;
        }

        /**
         * 堆已用（字节）。
         */
        public Long getHeapUsed() {
            return this.heapUsed;
        }

        /**
         * 堆已提交（字节）。
         */
        public Long getHeapCommitted() {
            return this.heapCommitted;
        }

        /**
         * 堆最大值（字节）。
         */
        public Long getHeapMax() {
            return this.heapMax;
        }

        /**
         * 非堆初始大小（字节）。
         */
        public Long getNonHeapInit() {
            return this.nonHeapInit;
        }

        /**
         * 非堆已用（字节）。
         */
        public Long getNonHeapUsed() {
            return this.nonHeapUsed;
        }

        /**
         * 非堆已提交（字节）。
         */
        public Long getNonHeapCommitted() {
            return this.nonHeapCommitted;
        }

        /**
         * 非堆最大值（字节）。
         */
        public Long getNonHeapMax() {
            return this.nonHeapMax;
        }

        /**
         * Runtime 空闲内存（字节）。
         */
        public Long getFreeMemory() {
            return this.freeMemory;
        }

        /**
         * Runtime 总内存（字节）。
         */
        public Long getTotalMemory() {
            return this.totalMemory;
        }

        /**
         * Runtime 最大内存（字节）。
         */
        public Long getMaxMemory() {
            return this.maxMemory;
        }

        /**
         * 堆初始大小（字节）。
         */
        public void setHeapInit(final Long heapInit) {
            this.heapInit = heapInit;
        }

        /**
         * 堆已用（字节）。
         */
        public void setHeapUsed(final Long heapUsed) {
            this.heapUsed = heapUsed;
        }

        /**
         * 堆已提交（字节）。
         */
        public void setHeapCommitted(final Long heapCommitted) {
            this.heapCommitted = heapCommitted;
        }

        /**
         * 堆最大值（字节）。
         */
        public void setHeapMax(final Long heapMax) {
            this.heapMax = heapMax;
        }

        /**
         * 非堆初始大小（字节）。
         */
        public void setNonHeapInit(final Long nonHeapInit) {
            this.nonHeapInit = nonHeapInit;
        }

        /**
         * 非堆已用（字节）。
         */
        public void setNonHeapUsed(final Long nonHeapUsed) {
            this.nonHeapUsed = nonHeapUsed;
        }

        /**
         * 非堆已提交（字节）。
         */
        public void setNonHeapCommitted(final Long nonHeapCommitted) {
            this.nonHeapCommitted = nonHeapCommitted;
        }

        /**
         * 非堆最大值（字节）。
         */
        public void setNonHeapMax(final Long nonHeapMax) {
            this.nonHeapMax = nonHeapMax;
        }

        /**
         * Runtime 空闲内存（字节）。
         */
        public void setFreeMemory(final Long freeMemory) {
            this.freeMemory = freeMemory;
        }

        /**
         * Runtime 总内存（字节）。
         */
        public void setTotalMemory(final Long totalMemory) {
            this.totalMemory = totalMemory;
        }

        /**
         * Runtime 最大内存（字节）。
         */
        public void setMaxMemory(final Long maxMemory) {
            this.maxMemory = maxMemory;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof ServerRuntimeView.MemoryInfo)) return false;
            final ServerRuntimeView.MemoryInfo other = (ServerRuntimeView.MemoryInfo) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            final java.lang.Object this$heapInit = this.getHeapInit();
            final java.lang.Object other$heapInit = other.getHeapInit();
            if (this$heapInit == null ? other$heapInit != null : !this$heapInit.equals(other$heapInit)) return false;
            final java.lang.Object this$heapUsed = this.getHeapUsed();
            final java.lang.Object other$heapUsed = other.getHeapUsed();
            if (this$heapUsed == null ? other$heapUsed != null : !this$heapUsed.equals(other$heapUsed)) return false;
            final java.lang.Object this$heapCommitted = this.getHeapCommitted();
            final java.lang.Object other$heapCommitted = other.getHeapCommitted();
            if (this$heapCommitted == null ? other$heapCommitted != null : !this$heapCommitted.equals(other$heapCommitted)) return false;
            final java.lang.Object this$heapMax = this.getHeapMax();
            final java.lang.Object other$heapMax = other.getHeapMax();
            if (this$heapMax == null ? other$heapMax != null : !this$heapMax.equals(other$heapMax)) return false;
            final java.lang.Object this$nonHeapInit = this.getNonHeapInit();
            final java.lang.Object other$nonHeapInit = other.getNonHeapInit();
            if (this$nonHeapInit == null ? other$nonHeapInit != null : !this$nonHeapInit.equals(other$nonHeapInit)) return false;
            final java.lang.Object this$nonHeapUsed = this.getNonHeapUsed();
            final java.lang.Object other$nonHeapUsed = other.getNonHeapUsed();
            if (this$nonHeapUsed == null ? other$nonHeapUsed != null : !this$nonHeapUsed.equals(other$nonHeapUsed)) return false;
            final java.lang.Object this$nonHeapCommitted = this.getNonHeapCommitted();
            final java.lang.Object other$nonHeapCommitted = other.getNonHeapCommitted();
            if (this$nonHeapCommitted == null ? other$nonHeapCommitted != null : !this$nonHeapCommitted.equals(other$nonHeapCommitted)) return false;
            final java.lang.Object this$nonHeapMax = this.getNonHeapMax();
            final java.lang.Object other$nonHeapMax = other.getNonHeapMax();
            if (this$nonHeapMax == null ? other$nonHeapMax != null : !this$nonHeapMax.equals(other$nonHeapMax)) return false;
            final java.lang.Object this$freeMemory = this.getFreeMemory();
            final java.lang.Object other$freeMemory = other.getFreeMemory();
            if (this$freeMemory == null ? other$freeMemory != null : !this$freeMemory.equals(other$freeMemory)) return false;
            final java.lang.Object this$totalMemory = this.getTotalMemory();
            final java.lang.Object other$totalMemory = other.getTotalMemory();
            if (this$totalMemory == null ? other$totalMemory != null : !this$totalMemory.equals(other$totalMemory)) return false;
            final java.lang.Object this$maxMemory = this.getMaxMemory();
            final java.lang.Object other$maxMemory = other.getMaxMemory();
            if (this$maxMemory == null ? other$maxMemory != null : !this$maxMemory.equals(other$maxMemory)) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof ServerRuntimeView.MemoryInfo;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final java.lang.Object $heapInit = this.getHeapInit();
            result = result * PRIME + ($heapInit == null ? 43 : $heapInit.hashCode());
            final java.lang.Object $heapUsed = this.getHeapUsed();
            result = result * PRIME + ($heapUsed == null ? 43 : $heapUsed.hashCode());
            final java.lang.Object $heapCommitted = this.getHeapCommitted();
            result = result * PRIME + ($heapCommitted == null ? 43 : $heapCommitted.hashCode());
            final java.lang.Object $heapMax = this.getHeapMax();
            result = result * PRIME + ($heapMax == null ? 43 : $heapMax.hashCode());
            final java.lang.Object $nonHeapInit = this.getNonHeapInit();
            result = result * PRIME + ($nonHeapInit == null ? 43 : $nonHeapInit.hashCode());
            final java.lang.Object $nonHeapUsed = this.getNonHeapUsed();
            result = result * PRIME + ($nonHeapUsed == null ? 43 : $nonHeapUsed.hashCode());
            final java.lang.Object $nonHeapCommitted = this.getNonHeapCommitted();
            result = result * PRIME + ($nonHeapCommitted == null ? 43 : $nonHeapCommitted.hashCode());
            final java.lang.Object $nonHeapMax = this.getNonHeapMax();
            result = result * PRIME + ($nonHeapMax == null ? 43 : $nonHeapMax.hashCode());
            final java.lang.Object $freeMemory = this.getFreeMemory();
            result = result * PRIME + ($freeMemory == null ? 43 : $freeMemory.hashCode());
            final java.lang.Object $totalMemory = this.getTotalMemory();
            result = result * PRIME + ($totalMemory == null ? 43 : $totalMemory.hashCode());
            final java.lang.Object $maxMemory = this.getMaxMemory();
            result = result * PRIME + ($maxMemory == null ? 43 : $maxMemory.hashCode());
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "ServerRuntimeView.MemoryInfo(heapInit=" + this.getHeapInit() + ", heapUsed=" + this.getHeapUsed() + ", heapCommitted=" + this.getHeapCommitted() + ", heapMax=" + this.getHeapMax() + ", nonHeapInit=" + this.getNonHeapInit() + ", nonHeapUsed=" + this.getNonHeapUsed() + ", nonHeapCommitted=" + this.getNonHeapCommitted() + ", nonHeapMax=" + this.getNonHeapMax() + ", freeMemory=" + this.getFreeMemory() + ", totalMemory=" + this.getTotalMemory() + ", maxMemory=" + this.getMaxMemory() + ")";
        }
    }


    /**
     * 操作系统信息。
     */
    public static class OsInfo {
        /**
         * 系统名称。
         */
        private String name;
        /**
         * 架构。
         */
        private String arch;
        /**
         * 版本。
         */
        private String version;
        /**
         * 可用处理器数。
         */
        private Integer availableProcessors;
        /**
         * 系统负载均值。
         */
        private Double systemLoadAverage;
        /**
         * 物理内存总量（字节）。
         */
        private Long totalMemorySize;
        /**
         * 物理内存空闲（字节）。
         */
        private Long freeMemorySize;
        /**
         * 主机名。
         */
        private String hostName;

        /** 无参构造，供反序列化使用。 */
        public OsInfo() {
        }

        /**
         * 系统名称。
         */
        public String getName() {
            return this.name;
        }

        /**
         * 架构。
         */
        public String getArch() {
            return this.arch;
        }

        /**
         * 版本。
         */
        public String getVersion() {
            return this.version;
        }

        /**
         * 可用处理器数。
         */
        public Integer getAvailableProcessors() {
            return this.availableProcessors;
        }

        /**
         * 系统负载均值。
         */
        public Double getSystemLoadAverage() {
            return this.systemLoadAverage;
        }

        /**
         * 物理内存总量（字节）。
         */
        public Long getTotalMemorySize() {
            return this.totalMemorySize;
        }

        /**
         * 物理内存空闲（字节）。
         */
        public Long getFreeMemorySize() {
            return this.freeMemorySize;
        }

        /**
         * 主机名。
         */
        public String getHostName() {
            return this.hostName;
        }

        /**
         * 系统名称。
         */
        public void setName(final String name) {
            this.name = name;
        }

        /**
         * 架构。
         */
        public void setArch(final String arch) {
            this.arch = arch;
        }

        /**
         * 版本。
         */
        public void setVersion(final String version) {
            this.version = version;
        }

        /**
         * 可用处理器数。
         */
        public void setAvailableProcessors(final Integer availableProcessors) {
            this.availableProcessors = availableProcessors;
        }

        /**
         * 系统负载均值。
         */
        public void setSystemLoadAverage(final Double systemLoadAverage) {
            this.systemLoadAverage = systemLoadAverage;
        }

        /**
         * 物理内存总量（字节）。
         */
        public void setTotalMemorySize(final Long totalMemorySize) {
            this.totalMemorySize = totalMemorySize;
        }

        /**
         * 物理内存空闲（字节）。
         */
        public void setFreeMemorySize(final Long freeMemorySize) {
            this.freeMemorySize = freeMemorySize;
        }

        /**
         * 主机名。
         */
        public void setHostName(final String hostName) {
            this.hostName = hostName;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof ServerRuntimeView.OsInfo)) return false;
            final ServerRuntimeView.OsInfo other = (ServerRuntimeView.OsInfo) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            final java.lang.Object this$availableProcessors = this.getAvailableProcessors();
            final java.lang.Object other$availableProcessors = other.getAvailableProcessors();
            if (this$availableProcessors == null ? other$availableProcessors != null : !this$availableProcessors.equals(other$availableProcessors)) return false;
            final java.lang.Object this$systemLoadAverage = this.getSystemLoadAverage();
            final java.lang.Object other$systemLoadAverage = other.getSystemLoadAverage();
            if (this$systemLoadAverage == null ? other$systemLoadAverage != null : !this$systemLoadAverage.equals(other$systemLoadAverage)) return false;
            final java.lang.Object this$totalMemorySize = this.getTotalMemorySize();
            final java.lang.Object other$totalMemorySize = other.getTotalMemorySize();
            if (this$totalMemorySize == null ? other$totalMemorySize != null : !this$totalMemorySize.equals(other$totalMemorySize)) return false;
            final java.lang.Object this$freeMemorySize = this.getFreeMemorySize();
            final java.lang.Object other$freeMemorySize = other.getFreeMemorySize();
            if (this$freeMemorySize == null ? other$freeMemorySize != null : !this$freeMemorySize.equals(other$freeMemorySize)) return false;
            final java.lang.Object this$name = this.getName();
            final java.lang.Object other$name = other.getName();
            if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
            final java.lang.Object this$arch = this.getArch();
            final java.lang.Object other$arch = other.getArch();
            if (this$arch == null ? other$arch != null : !this$arch.equals(other$arch)) return false;
            final java.lang.Object this$version = this.getVersion();
            final java.lang.Object other$version = other.getVersion();
            if (this$version == null ? other$version != null : !this$version.equals(other$version)) return false;
            final java.lang.Object this$hostName = this.getHostName();
            final java.lang.Object other$hostName = other.getHostName();
            if (this$hostName == null ? other$hostName != null : !this$hostName.equals(other$hostName)) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof ServerRuntimeView.OsInfo;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final java.lang.Object $availableProcessors = this.getAvailableProcessors();
            result = result * PRIME + ($availableProcessors == null ? 43 : $availableProcessors.hashCode());
            final java.lang.Object $systemLoadAverage = this.getSystemLoadAverage();
            result = result * PRIME + ($systemLoadAverage == null ? 43 : $systemLoadAverage.hashCode());
            final java.lang.Object $totalMemorySize = this.getTotalMemorySize();
            result = result * PRIME + ($totalMemorySize == null ? 43 : $totalMemorySize.hashCode());
            final java.lang.Object $freeMemorySize = this.getFreeMemorySize();
            result = result * PRIME + ($freeMemorySize == null ? 43 : $freeMemorySize.hashCode());
            final java.lang.Object $name = this.getName();
            result = result * PRIME + ($name == null ? 43 : $name.hashCode());
            final java.lang.Object $arch = this.getArch();
            result = result * PRIME + ($arch == null ? 43 : $arch.hashCode());
            final java.lang.Object $version = this.getVersion();
            result = result * PRIME + ($version == null ? 43 : $version.hashCode());
            final java.lang.Object $hostName = this.getHostName();
            result = result * PRIME + ($hostName == null ? 43 : $hostName.hashCode());
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "ServerRuntimeView.OsInfo(name=" + this.getName() + ", arch=" + this.getArch() + ", version=" + this.getVersion() + ", availableProcessors=" + this.getAvailableProcessors() + ", systemLoadAverage=" + this.getSystemLoadAverage() + ", totalMemorySize=" + this.getTotalMemorySize() + ", freeMemorySize=" + this.getFreeMemorySize() + ", hostName=" + this.getHostName() + ")";
        }
    }


    /**
     * 磁盘分区信息。
     */
    public static class DiskInfo {
        /**
         * 挂载路径。
         */
        private String path;
        /**
         * 总空间（字节）。
         */
        private Long totalSpace;
        /**
         * 空闲空间（字节）。
         */
        private Long freeSpace;
        /**
         * 可用空间（字节）。
         */
        private Long usableSpace;

        /** 无参构造，供反序列化使用。 */
        public DiskInfo() {
        }

        /**
         * 挂载路径。
         */
        public String getPath() {
            return this.path;
        }

        /**
         * 总空间（字节）。
         */
        public Long getTotalSpace() {
            return this.totalSpace;
        }

        /**
         * 空闲空间（字节）。
         */
        public Long getFreeSpace() {
            return this.freeSpace;
        }

        /**
         * 可用空间（字节）。
         */
        public Long getUsableSpace() {
            return this.usableSpace;
        }

        /**
         * 挂载路径。
         */
        public void setPath(final String path) {
            this.path = path;
        }

        /**
         * 总空间（字节）。
         */
        public void setTotalSpace(final Long totalSpace) {
            this.totalSpace = totalSpace;
        }

        /**
         * 空闲空间（字节）。
         */
        public void setFreeSpace(final Long freeSpace) {
            this.freeSpace = freeSpace;
        }

        /**
         * 可用空间（字节）。
         */
        public void setUsableSpace(final Long usableSpace) {
            this.usableSpace = usableSpace;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof ServerRuntimeView.DiskInfo)) return false;
            final ServerRuntimeView.DiskInfo other = (ServerRuntimeView.DiskInfo) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            final java.lang.Object this$totalSpace = this.getTotalSpace();
            final java.lang.Object other$totalSpace = other.getTotalSpace();
            if (this$totalSpace == null ? other$totalSpace != null : !this$totalSpace.equals(other$totalSpace)) return false;
            final java.lang.Object this$freeSpace = this.getFreeSpace();
            final java.lang.Object other$freeSpace = other.getFreeSpace();
            if (this$freeSpace == null ? other$freeSpace != null : !this$freeSpace.equals(other$freeSpace)) return false;
            final java.lang.Object this$usableSpace = this.getUsableSpace();
            final java.lang.Object other$usableSpace = other.getUsableSpace();
            if (this$usableSpace == null ? other$usableSpace != null : !this$usableSpace.equals(other$usableSpace)) return false;
            final java.lang.Object this$path = this.getPath();
            final java.lang.Object other$path = other.getPath();
            if (this$path == null ? other$path != null : !this$path.equals(other$path)) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof ServerRuntimeView.DiskInfo;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final java.lang.Object $totalSpace = this.getTotalSpace();
            result = result * PRIME + ($totalSpace == null ? 43 : $totalSpace.hashCode());
            final java.lang.Object $freeSpace = this.getFreeSpace();
            result = result * PRIME + ($freeSpace == null ? 43 : $freeSpace.hashCode());
            final java.lang.Object $usableSpace = this.getUsableSpace();
            result = result * PRIME + ($usableSpace == null ? 43 : $usableSpace.hashCode());
            final java.lang.Object $path = this.getPath();
            result = result * PRIME + ($path == null ? 43 : $path.hashCode());
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "ServerRuntimeView.DiskInfo(path=" + this.getPath() + ", totalSpace=" + this.getTotalSpace() + ", freeSpace=" + this.getFreeSpace() + ", usableSpace=" + this.getUsableSpace() + ")";
        }
    }


    /**
     * 数据源连接池信息。
     */
    public static class DataSourceInfo {
        /**
         * 是否可用。
         */
        private Boolean available;
        /**
         * 连接池类型。
         */
        private String poolType;
        /**
         * JDBC URL（敏感项已脱敏）。
         */
        private String jdbcUrl;
        /**
         * 用户名。
         */
        private String username;
        /**
         * 驱动类名。
         */
        private String driverClassName;
        /**
         * 最大连接数。
         */
        private Integer maximumPoolSize;
        /**
         * 最小空闲连接数。
         */
        private Integer minimumIdle;
        /**
         * 活跃连接数。
         */
        private Integer activeConnections;
        /**
         * 空闲连接数。
         */
        private Integer idleConnections;
        /**
         * 总连接数。
         */
        private Integer totalConnections;
        /**
         * 等待连接的线程数。
         */
        private Integer threadsAwaitingConnection;
        /**
         * 附加说明或错误信息。
         */
        private String message;

        /** 无参构造，供反序列化使用。 */
        public DataSourceInfo() {
        }

        /**
         * 是否可用。
         */
        public Boolean getAvailable() {
            return this.available;
        }

        /**
         * 连接池类型。
         */
        public String getPoolType() {
            return this.poolType;
        }

        /**
         * JDBC URL（敏感项已脱敏）。
         */
        public String getJdbcUrl() {
            return this.jdbcUrl;
        }

        /**
         * 用户名。
         */
        public String getUsername() {
            return this.username;
        }

        /**
         * 驱动类名。
         */
        public String getDriverClassName() {
            return this.driverClassName;
        }

        /**
         * 最大连接数。
         */
        public Integer getMaximumPoolSize() {
            return this.maximumPoolSize;
        }

        /**
         * 最小空闲连接数。
         */
        public Integer getMinimumIdle() {
            return this.minimumIdle;
        }

        /**
         * 活跃连接数。
         */
        public Integer getActiveConnections() {
            return this.activeConnections;
        }

        /**
         * 空闲连接数。
         */
        public Integer getIdleConnections() {
            return this.idleConnections;
        }

        /**
         * 总连接数。
         */
        public Integer getTotalConnections() {
            return this.totalConnections;
        }

        /**
         * 等待连接的线程数。
         */
        public Integer getThreadsAwaitingConnection() {
            return this.threadsAwaitingConnection;
        }

        /**
         * 附加说明或错误信息。
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * 是否可用。
         */
        public void setAvailable(final Boolean available) {
            this.available = available;
        }

        /**
         * 连接池类型。
         */
        public void setPoolType(final String poolType) {
            this.poolType = poolType;
        }

        /**
         * JDBC URL（敏感项已脱敏）。
         */
        public void setJdbcUrl(final String jdbcUrl) {
            this.jdbcUrl = jdbcUrl;
        }

        /**
         * 用户名。
         */
        public void setUsername(final String username) {
            this.username = username;
        }

        /**
         * 驱动类名。
         */
        public void setDriverClassName(final String driverClassName) {
            this.driverClassName = driverClassName;
        }

        /**
         * 最大连接数。
         */
        public void setMaximumPoolSize(final Integer maximumPoolSize) {
            this.maximumPoolSize = maximumPoolSize;
        }

        /**
         * 最小空闲连接数。
         */
        public void setMinimumIdle(final Integer minimumIdle) {
            this.minimumIdle = minimumIdle;
        }

        /**
         * 活跃连接数。
         */
        public void setActiveConnections(final Integer activeConnections) {
            this.activeConnections = activeConnections;
        }

        /**
         * 空闲连接数。
         */
        public void setIdleConnections(final Integer idleConnections) {
            this.idleConnections = idleConnections;
        }

        /**
         * 总连接数。
         */
        public void setTotalConnections(final Integer totalConnections) {
            this.totalConnections = totalConnections;
        }

        /**
         * 等待连接的线程数。
         */
        public void setThreadsAwaitingConnection(final Integer threadsAwaitingConnection) {
            this.threadsAwaitingConnection = threadsAwaitingConnection;
        }

        /**
         * 附加说明或错误信息。
         */
        public void setMessage(final String message) {
            this.message = message;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof ServerRuntimeView.DataSourceInfo)) return false;
            final ServerRuntimeView.DataSourceInfo other = (ServerRuntimeView.DataSourceInfo) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            final java.lang.Object this$available = this.getAvailable();
            final java.lang.Object other$available = other.getAvailable();
            if (this$available == null ? other$available != null : !this$available.equals(other$available)) return false;
            final java.lang.Object this$maximumPoolSize = this.getMaximumPoolSize();
            final java.lang.Object other$maximumPoolSize = other.getMaximumPoolSize();
            if (this$maximumPoolSize == null ? other$maximumPoolSize != null : !this$maximumPoolSize.equals(other$maximumPoolSize)) return false;
            final java.lang.Object this$minimumIdle = this.getMinimumIdle();
            final java.lang.Object other$minimumIdle = other.getMinimumIdle();
            if (this$minimumIdle == null ? other$minimumIdle != null : !this$minimumIdle.equals(other$minimumIdle)) return false;
            final java.lang.Object this$activeConnections = this.getActiveConnections();
            final java.lang.Object other$activeConnections = other.getActiveConnections();
            if (this$activeConnections == null ? other$activeConnections != null : !this$activeConnections.equals(other$activeConnections)) return false;
            final java.lang.Object this$idleConnections = this.getIdleConnections();
            final java.lang.Object other$idleConnections = other.getIdleConnections();
            if (this$idleConnections == null ? other$idleConnections != null : !this$idleConnections.equals(other$idleConnections)) return false;
            final java.lang.Object this$totalConnections = this.getTotalConnections();
            final java.lang.Object other$totalConnections = other.getTotalConnections();
            if (this$totalConnections == null ? other$totalConnections != null : !this$totalConnections.equals(other$totalConnections)) return false;
            final java.lang.Object this$threadsAwaitingConnection = this.getThreadsAwaitingConnection();
            final java.lang.Object other$threadsAwaitingConnection = other.getThreadsAwaitingConnection();
            if (this$threadsAwaitingConnection == null ? other$threadsAwaitingConnection != null : !this$threadsAwaitingConnection.equals(other$threadsAwaitingConnection)) return false;
            final java.lang.Object this$poolType = this.getPoolType();
            final java.lang.Object other$poolType = other.getPoolType();
            if (this$poolType == null ? other$poolType != null : !this$poolType.equals(other$poolType)) return false;
            final java.lang.Object this$jdbcUrl = this.getJdbcUrl();
            final java.lang.Object other$jdbcUrl = other.getJdbcUrl();
            if (this$jdbcUrl == null ? other$jdbcUrl != null : !this$jdbcUrl.equals(other$jdbcUrl)) return false;
            final java.lang.Object this$username = this.getUsername();
            final java.lang.Object other$username = other.getUsername();
            if (this$username == null ? other$username != null : !this$username.equals(other$username)) return false;
            final java.lang.Object this$driverClassName = this.getDriverClassName();
            final java.lang.Object other$driverClassName = other.getDriverClassName();
            if (this$driverClassName == null ? other$driverClassName != null : !this$driverClassName.equals(other$driverClassName)) return false;
            final java.lang.Object this$message = this.getMessage();
            final java.lang.Object other$message = other.getMessage();
            if (this$message == null ? other$message != null : !this$message.equals(other$message)) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof ServerRuntimeView.DataSourceInfo;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final java.lang.Object $available = this.getAvailable();
            result = result * PRIME + ($available == null ? 43 : $available.hashCode());
            final java.lang.Object $maximumPoolSize = this.getMaximumPoolSize();
            result = result * PRIME + ($maximumPoolSize == null ? 43 : $maximumPoolSize.hashCode());
            final java.lang.Object $minimumIdle = this.getMinimumIdle();
            result = result * PRIME + ($minimumIdle == null ? 43 : $minimumIdle.hashCode());
            final java.lang.Object $activeConnections = this.getActiveConnections();
            result = result * PRIME + ($activeConnections == null ? 43 : $activeConnections.hashCode());
            final java.lang.Object $idleConnections = this.getIdleConnections();
            result = result * PRIME + ($idleConnections == null ? 43 : $idleConnections.hashCode());
            final java.lang.Object $totalConnections = this.getTotalConnections();
            result = result * PRIME + ($totalConnections == null ? 43 : $totalConnections.hashCode());
            final java.lang.Object $threadsAwaitingConnection = this.getThreadsAwaitingConnection();
            result = result * PRIME + ($threadsAwaitingConnection == null ? 43 : $threadsAwaitingConnection.hashCode());
            final java.lang.Object $poolType = this.getPoolType();
            result = result * PRIME + ($poolType == null ? 43 : $poolType.hashCode());
            final java.lang.Object $jdbcUrl = this.getJdbcUrl();
            result = result * PRIME + ($jdbcUrl == null ? 43 : $jdbcUrl.hashCode());
            final java.lang.Object $username = this.getUsername();
            result = result * PRIME + ($username == null ? 43 : $username.hashCode());
            final java.lang.Object $driverClassName = this.getDriverClassName();
            result = result * PRIME + ($driverClassName == null ? 43 : $driverClassName.hashCode());
            final java.lang.Object $message = this.getMessage();
            result = result * PRIME + ($message == null ? 43 : $message.hashCode());
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "ServerRuntimeView.DataSourceInfo(available=" + this.getAvailable() + ", poolType=" + this.getPoolType() + ", jdbcUrl=" + this.getJdbcUrl() + ", username=" + this.getUsername() + ", driverClassName=" + this.getDriverClassName() + ", maximumPoolSize=" + this.getMaximumPoolSize() + ", minimumIdle=" + this.getMinimumIdle() + ", activeConnections=" + this.getActiveConnections() + ", idleConnections=" + this.getIdleConnections() + ", totalConnections=" + this.getTotalConnections() + ", threadsAwaitingConnection=" + this.getThreadsAwaitingConnection() + ", message=" + this.getMessage() + ")";
        }
    }


    /**
     * Redis 运行时信息。
     */
    public static class RedisRuntimeInfo {
        /**
         * 是否可用。
         */
        private Boolean available;
        /**
         * PING 响应。
         */
        private String pong;
        /**
         * Redis 版本。
         */
        private String redisVersion;
        /**
         * 当前库 Key 数。
         */
        private Long dbSize;
        /**
         * 已用内存（人类可读）。
         */
        private String usedMemoryHuman;
        /**
         * 附加说明或错误信息。
         */
        private String message;

        /** 无参构造，供反序列化使用。 */
        public RedisRuntimeInfo() {
        }

        /**
         * 是否可用。
         */
        public Boolean getAvailable() {
            return this.available;
        }

        /**
         * PING 响应。
         */
        public String getPong() {
            return this.pong;
        }

        /**
         * Redis 版本。
         */
        public String getRedisVersion() {
            return this.redisVersion;
        }

        /**
         * 当前库 Key 数。
         */
        public Long getDbSize() {
            return this.dbSize;
        }

        /**
         * 已用内存（人类可读）。
         */
        public String getUsedMemoryHuman() {
            return this.usedMemoryHuman;
        }

        /**
         * 附加说明或错误信息。
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * 是否可用。
         */
        public void setAvailable(final Boolean available) {
            this.available = available;
        }

        /**
         * PING 响应。
         */
        public void setPong(final String pong) {
            this.pong = pong;
        }

        /**
         * Redis 版本。
         */
        public void setRedisVersion(final String redisVersion) {
            this.redisVersion = redisVersion;
        }

        /**
         * 当前库 Key 数。
         */
        public void setDbSize(final Long dbSize) {
            this.dbSize = dbSize;
        }

        /**
         * 已用内存（人类可读）。
         */
        public void setUsedMemoryHuman(final String usedMemoryHuman) {
            this.usedMemoryHuman = usedMemoryHuman;
        }

        /**
         * 附加说明或错误信息。
         */
        public void setMessage(final String message) {
            this.message = message;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof ServerRuntimeView.RedisRuntimeInfo)) return false;
            final ServerRuntimeView.RedisRuntimeInfo other = (ServerRuntimeView.RedisRuntimeInfo) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            final java.lang.Object this$available = this.getAvailable();
            final java.lang.Object other$available = other.getAvailable();
            if (this$available == null ? other$available != null : !this$available.equals(other$available)) return false;
            final java.lang.Object this$dbSize = this.getDbSize();
            final java.lang.Object other$dbSize = other.getDbSize();
            if (this$dbSize == null ? other$dbSize != null : !this$dbSize.equals(other$dbSize)) return false;
            final java.lang.Object this$pong = this.getPong();
            final java.lang.Object other$pong = other.getPong();
            if (this$pong == null ? other$pong != null : !this$pong.equals(other$pong)) return false;
            final java.lang.Object this$redisVersion = this.getRedisVersion();
            final java.lang.Object other$redisVersion = other.getRedisVersion();
            if (this$redisVersion == null ? other$redisVersion != null : !this$redisVersion.equals(other$redisVersion)) return false;
            final java.lang.Object this$usedMemoryHuman = this.getUsedMemoryHuman();
            final java.lang.Object other$usedMemoryHuman = other.getUsedMemoryHuman();
            if (this$usedMemoryHuman == null ? other$usedMemoryHuman != null : !this$usedMemoryHuman.equals(other$usedMemoryHuman)) return false;
            final java.lang.Object this$message = this.getMessage();
            final java.lang.Object other$message = other.getMessage();
            if (this$message == null ? other$message != null : !this$message.equals(other$message)) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof ServerRuntimeView.RedisRuntimeInfo;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final java.lang.Object $available = this.getAvailable();
            result = result * PRIME + ($available == null ? 43 : $available.hashCode());
            final java.lang.Object $dbSize = this.getDbSize();
            result = result * PRIME + ($dbSize == null ? 43 : $dbSize.hashCode());
            final java.lang.Object $pong = this.getPong();
            result = result * PRIME + ($pong == null ? 43 : $pong.hashCode());
            final java.lang.Object $redisVersion = this.getRedisVersion();
            result = result * PRIME + ($redisVersion == null ? 43 : $redisVersion.hashCode());
            final java.lang.Object $usedMemoryHuman = this.getUsedMemoryHuman();
            result = result * PRIME + ($usedMemoryHuman == null ? 43 : $usedMemoryHuman.hashCode());
            final java.lang.Object $message = this.getMessage();
            result = result * PRIME + ($message == null ? 43 : $message.hashCode());
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "ServerRuntimeView.RedisRuntimeInfo(available=" + this.getAvailable() + ", pong=" + this.getPong() + ", redisVersion=" + this.getRedisVersion() + ", dbSize=" + this.getDbSize() + ", usedMemoryHuman=" + this.getUsedMemoryHuman() + ", message=" + this.getMessage() + ")";
        }
    }

    /** 无参构造，供反序列化使用。 */
    public ServerRuntimeView() {
    }

    /**
     * 应用信息。
     */
    public AppInfo getApp() {
        return this.app;
    }

    /**
     * JVM 信息。
     */
    public JvmInfo getJvm() {
        return this.jvm;
    }

    /**
     * 内存信息。
     */
    public MemoryInfo getMemory() {
        return this.memory;
    }

    /**
     * 操作系统信息。
     */
    public OsInfo getOs() {
        return this.os;
    }

    /**
     * 磁盘列表。
     */
    public List<DiskInfo> getDisks() {
        return this.disks;
    }

    /**
     * 数据源连接池信息。
     */
    public DataSourceInfo getDataSource() {
        return this.dataSource;
    }

    /**
     * Redis 运行时信息。
     */
    public RedisRuntimeInfo getRedis() {
        return this.redis;
    }

    /**
     * 系统属性（敏感项已脱敏）。
     */
    public Map<String, String> getSystemProperties() {
        return this.systemProperties;
    }

    /**
     * 环境变量（敏感项已脱敏）。
     */
    public Map<String, String> getEnvironment() {
        return this.environment;
    }

    /**
     * 采集时间。
     */
    public Instant getCollectedAt() {
        return this.collectedAt;
    }

    /**
     * 应用信息。
     */
    public void setApp(final AppInfo app) {
        this.app = app;
    }

    /**
     * JVM 信息。
     */
    public void setJvm(final JvmInfo jvm) {
        this.jvm = jvm;
    }

    /**
     * 内存信息。
     */
    public void setMemory(final MemoryInfo memory) {
        this.memory = memory;
    }

    /**
     * 操作系统信息。
     */
    public void setOs(final OsInfo os) {
        this.os = os;
    }

    /**
     * 磁盘列表。
     */
    public void setDisks(final List<DiskInfo> disks) {
        this.disks = disks;
    }

    /**
     * 数据源连接池信息。
     */
    public void setDataSource(final DataSourceInfo dataSource) {
        this.dataSource = dataSource;
    }

    /**
     * Redis 运行时信息。
     */
    public void setRedis(final RedisRuntimeInfo redis) {
        this.redis = redis;
    }

    /**
     * 系统属性（敏感项已脱敏）。
     */
    public void setSystemProperties(final Map<String, String> systemProperties) {
        this.systemProperties = systemProperties;
    }

    /**
     * 环境变量（敏感项已脱敏）。
     */
    public void setEnvironment(final Map<String, String> environment) {
        this.environment = environment;
    }

    /**
     * 采集时间。
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    public void setCollectedAt(final Instant collectedAt) {
        this.collectedAt = collectedAt;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof ServerRuntimeView)) return false;
        final ServerRuntimeView other = (ServerRuntimeView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$app = this.getApp();
        final java.lang.Object other$app = other.getApp();
        if (this$app == null ? other$app != null : !this$app.equals(other$app)) return false;
        final java.lang.Object this$jvm = this.getJvm();
        final java.lang.Object other$jvm = other.getJvm();
        if (this$jvm == null ? other$jvm != null : !this$jvm.equals(other$jvm)) return false;
        final java.lang.Object this$memory = this.getMemory();
        final java.lang.Object other$memory = other.getMemory();
        if (this$memory == null ? other$memory != null : !this$memory.equals(other$memory)) return false;
        final java.lang.Object this$os = this.getOs();
        final java.lang.Object other$os = other.getOs();
        if (this$os == null ? other$os != null : !this$os.equals(other$os)) return false;
        final java.lang.Object this$disks = this.getDisks();
        final java.lang.Object other$disks = other.getDisks();
        if (this$disks == null ? other$disks != null : !this$disks.equals(other$disks)) return false;
        final java.lang.Object this$dataSource = this.getDataSource();
        final java.lang.Object other$dataSource = other.getDataSource();
        if (this$dataSource == null ? other$dataSource != null : !this$dataSource.equals(other$dataSource)) return false;
        final java.lang.Object this$redis = this.getRedis();
        final java.lang.Object other$redis = other.getRedis();
        if (this$redis == null ? other$redis != null : !this$redis.equals(other$redis)) return false;
        final java.lang.Object this$systemProperties = this.getSystemProperties();
        final java.lang.Object other$systemProperties = other.getSystemProperties();
        if (this$systemProperties == null ? other$systemProperties != null : !this$systemProperties.equals(other$systemProperties)) return false;
        final java.lang.Object this$environment = this.getEnvironment();
        final java.lang.Object other$environment = other.getEnvironment();
        if (this$environment == null ? other$environment != null : !this$environment.equals(other$environment)) return false;
        final java.lang.Object this$collectedAt = this.getCollectedAt();
        final java.lang.Object other$collectedAt = other.getCollectedAt();
        if (this$collectedAt == null ? other$collectedAt != null : !this$collectedAt.equals(other$collectedAt)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof ServerRuntimeView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $app = this.getApp();
        result = result * PRIME + ($app == null ? 43 : $app.hashCode());
        final java.lang.Object $jvm = this.getJvm();
        result = result * PRIME + ($jvm == null ? 43 : $jvm.hashCode());
        final java.lang.Object $memory = this.getMemory();
        result = result * PRIME + ($memory == null ? 43 : $memory.hashCode());
        final java.lang.Object $os = this.getOs();
        result = result * PRIME + ($os == null ? 43 : $os.hashCode());
        final java.lang.Object $disks = this.getDisks();
        result = result * PRIME + ($disks == null ? 43 : $disks.hashCode());
        final java.lang.Object $dataSource = this.getDataSource();
        result = result * PRIME + ($dataSource == null ? 43 : $dataSource.hashCode());
        final java.lang.Object $redis = this.getRedis();
        result = result * PRIME + ($redis == null ? 43 : $redis.hashCode());
        final java.lang.Object $systemProperties = this.getSystemProperties();
        result = result * PRIME + ($systemProperties == null ? 43 : $systemProperties.hashCode());
        final java.lang.Object $environment = this.getEnvironment();
        result = result * PRIME + ($environment == null ? 43 : $environment.hashCode());
        final java.lang.Object $collectedAt = this.getCollectedAt();
        result = result * PRIME + ($collectedAt == null ? 43 : $collectedAt.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "ServerRuntimeView(app=" + this.getApp() + ", jvm=" + this.getJvm() + ", memory=" + this.getMemory() + ", os=" + this.getOs() + ", disks=" + this.getDisks() + ", dataSource=" + this.getDataSource() + ", redis=" + this.getRedis() + ", systemProperties=" + this.getSystemProperties() + ", environment=" + this.getEnvironment() + ", collectedAt=" + this.getCollectedAt() + ")";
    }
}
