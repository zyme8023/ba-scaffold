window.webConfig = {
    imageUrl: () => {
        const urlObj = new URL(window.location.href);
        const baseUrl = `${urlObj.protocol}//${urlObj.hostname}:8080`;
        return baseUrl;
    },
    title:"动态修改标题"
}