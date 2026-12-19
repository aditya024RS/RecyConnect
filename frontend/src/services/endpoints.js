const configuredBaseUrl = (import.meta.env.VITE_API_BASE_URL || '').trim();

const withPrefix = (prefix) => {
  if (configuredBaseUrl) {
    return `${configuredBaseUrl}${prefix}`;
  }
  return prefix;
};

export const buildApiBaseUrl = () => withPrefix('/api');

export const buildAuthBaseUrl = () => withPrefix('/auth');

export const buildOauth2GoogleUrl = () => withPrefix('/oauth2/authorization/google');

export const buildWsUrl = () => withPrefix('/ws');
