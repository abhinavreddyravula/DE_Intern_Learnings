function fn() {

  var env = karate.env;

  if (!env) {
    env = 'qa';
  }

  var config = {};

if (env == 'dev') {
    config.baseUrl = 'https://jsonplaceholder.typicode.com';
    config.envName = 'DEV';
}

if (env == 'qa') {
    config.baseUrl = 'https://jsonplaceholder.typicode.com';
    config.envName = 'QA';
}

  return config;
}