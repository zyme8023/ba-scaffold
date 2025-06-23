export default {
    init: "Hello World",
    aside: {},
    axios:{
        500: '服务器异常，请联系管理员或重试',
        404: '找不到服务接口',
    },
    header: {
        title: 'Admin System',
        language: {
            title: 'Select language',
            en: 'English',
            zh: 'Chinese',
            ru: 'Russian'
        },
        user: {
            info: 'Personal information',
            out: 'Exit',
        }
    },
    router: {
        index: 'Index',
        notFound: '404',
        dashboard: 'Dashboard',
        example: {
            title: 'example',
            combined: 'combined',
            optionBased: 'option',
            optionBasedLayout: 'option-layout'
        },
        sysManager:{
            title: 'System',
            user: 'User',
            role: 'Role',
            menu: 'Menu',
            setting: 'Setting',
            operationLog: 'Operation log',
        }
    },
    login: {
        slogan: 'Welcome to use',
        account: 'Account',
        password: 'Password',
        login: 'Login',
        10001: 'Please enter your account information',
        10002: 'The length is between 3 and 5 characters',
        10003: 'Please enter your password'
    },
    notFound: {
        title: 'No related resource was found'
    },
    btn: {
        return: 'Go back',
        edit: 'Edit',
        del: 'Delete',
        add: 'Add',
        operations: 'Operations',
        delMsg: 'Are you sure to delete this?',
        info: 'Details',
        cancel: 'Cancel',
        confirm: 'Confirm',
        searchTitle: 'Conditional search',
        search: 'Search',
        refresh: 'Refresh'
    },

}