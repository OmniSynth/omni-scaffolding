package com.omni.scaffolding.modules.ops.dto;

/**
 * MySQL 进程列表项。
 */
public class MysqlProcessView {
    /**
     * 连接 ID。
     */
    private Long id;
    /**
     * 用户名。
     */
    private String user;
    /**
     * 客户端主机。
     */
    private String host;
    /**
     * 当前库。
     */
    private String db;
    /**
     * 命令类型。
     */
    private String command;
    /**
     * 执行时长（秒）。
     */
    private Long time;
    /**
     * 状态。
     */
    private String state;
    /**
     * 当前 SQL。
     */
    private String info;

    /** 无参构造，供反序列化使用。 */
    public MysqlProcessView() {
    }

    /**
     * 连接 ID。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 用户名。
     */
    public String getUser() {
        return this.user;
    }

    /**
     * 客户端主机。
     */
    public String getHost() {
        return this.host;
    }

    /**
     * 当前库。
     */
    public String getDb() {
        return this.db;
    }

    /**
     * 命令类型。
     */
    public String getCommand() {
        return this.command;
    }

    /**
     * 执行时长（秒）。
     */
    public Long getTime() {
        return this.time;
    }

    /**
     * 状态。
     */
    public String getState() {
        return this.state;
    }

    /**
     * 当前 SQL。
     */
    public String getInfo() {
        return this.info;
    }

    /**
     * 连接 ID。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 用户名。
     */
    public void setUser(final String user) {
        this.user = user;
    }

    /**
     * 客户端主机。
     */
    public void setHost(final String host) {
        this.host = host;
    }

    /**
     * 当前库。
     */
    public void setDb(final String db) {
        this.db = db;
    }

    /**
     * 命令类型。
     */
    public void setCommand(final String command) {
        this.command = command;
    }

    /**
     * 执行时长（秒）。
     */
    public void setTime(final Long time) {
        this.time = time;
    }

    /**
     * 状态。
     */
    public void setState(final String state) {
        this.state = state;
    }

    /**
     * 当前 SQL。
     */
    public void setInfo(final String info) {
        this.info = info;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof MysqlProcessView)) return false;
        final MysqlProcessView other = (MysqlProcessView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$time = this.getTime();
        final java.lang.Object other$time = other.getTime();
        if (this$time == null ? other$time != null : !this$time.equals(other$time)) return false;
        final java.lang.Object this$user = this.getUser();
        final java.lang.Object other$user = other.getUser();
        if (this$user == null ? other$user != null : !this$user.equals(other$user)) return false;
        final java.lang.Object this$host = this.getHost();
        final java.lang.Object other$host = other.getHost();
        if (this$host == null ? other$host != null : !this$host.equals(other$host)) return false;
        final java.lang.Object this$db = this.getDb();
        final java.lang.Object other$db = other.getDb();
        if (this$db == null ? other$db != null : !this$db.equals(other$db)) return false;
        final java.lang.Object this$command = this.getCommand();
        final java.lang.Object other$command = other.getCommand();
        if (this$command == null ? other$command != null : !this$command.equals(other$command)) return false;
        final java.lang.Object this$state = this.getState();
        final java.lang.Object other$state = other.getState();
        if (this$state == null ? other$state != null : !this$state.equals(other$state)) return false;
        final java.lang.Object this$info = this.getInfo();
        final java.lang.Object other$info = other.getInfo();
        if (this$info == null ? other$info != null : !this$info.equals(other$info)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof MysqlProcessView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $time = this.getTime();
        result = result * PRIME + ($time == null ? 43 : $time.hashCode());
        final java.lang.Object $user = this.getUser();
        result = result * PRIME + ($user == null ? 43 : $user.hashCode());
        final java.lang.Object $host = this.getHost();
        result = result * PRIME + ($host == null ? 43 : $host.hashCode());
        final java.lang.Object $db = this.getDb();
        result = result * PRIME + ($db == null ? 43 : $db.hashCode());
        final java.lang.Object $command = this.getCommand();
        result = result * PRIME + ($command == null ? 43 : $command.hashCode());
        final java.lang.Object $state = this.getState();
        result = result * PRIME + ($state == null ? 43 : $state.hashCode());
        final java.lang.Object $info = this.getInfo();
        result = result * PRIME + ($info == null ? 43 : $info.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "MysqlProcessView(id=" + this.getId() + ", user=" + this.getUser() + ", host=" + this.getHost() + ", db=" + this.getDb() + ", command=" + this.getCommand() + ", time=" + this.getTime() + ", state=" + this.getState() + ", info=" + this.getInfo() + ")";
    }
}
