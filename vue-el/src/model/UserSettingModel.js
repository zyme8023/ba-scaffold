import i18n from '@/language/index'

export const t = i18n.global.t

export default function UserSettingModel(accountLength, passwordLever,passwordExpired,forcedModification
,closedTime,passwordLength,passwordInit,tokenExpired,errorCount) {
    this.accountLength = accountLength;
    this.passwordLever = passwordLever;
    this.passwordExpired = passwordExpired;
    this.forcedModification = forcedModification;
    this.closedTime = closedTime;
    this.passwordLength = passwordLength;
    this.passwordInit = passwordInit;
    this.tokenExpired = tokenExpired;
    this.errorCount = errorCount;

    this.rules = {
        password: [
            {required: true, message: t('user.7'), trigger: 'blur'},
            {min: 6, message: t('user.9'), trigger: 'blur'}
        ],
        okPassword: [
            {required: true, message: t('user.8'), trigger: 'blur'},
            {min: 6, message: t('user.9'), trigger: 'blur'}
        ]
    }
}