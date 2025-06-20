import i18n from '@/language/index'

export const t = i18n.global.t

export default function LoginModel(account, password) {
    this.account = account;
    this.password = password;

    this.rules = {
        account: [
            {required: true, message: t('login.10001'), trigger: 'blur'},
            {min: 6, message: t('login.10002'), trigger: 'blur'}
        ],
        password: [
            {required: true, message: t('login.10003'), trigger: 'blur'}
        ]
    }
}