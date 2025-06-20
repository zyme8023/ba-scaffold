import i18n from '@/language/index'

export const t = i18n.global.t

export default function LogModel(id, logName,logMethod,logPath,logParam,logResultCode,createTime) {
    this.id = id;
    this.logName = logName;
    this.logMethod = logMethod;
    this.logPath = logPath;
    this.logParam = logParam;
    this.logResultCode = logResultCode;
    this.createTime = createTime;

}