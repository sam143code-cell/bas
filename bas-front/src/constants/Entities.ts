// General Names

export const INJECT = 'INJECT';
export const SIMULATION = 'SIMULATION';
export const SCENARIO = 'SCENARIO';

// Collectors
export const CROWDSTRIKE = 'bas_crowdstrike';
export const DEFENDER = 'bas_microsoft_defender';
export const SENTINEL = 'bas_microsoft_sentinel';
export const SPLUNK = 'bas_splunk_es';

export const COLLECTOR_LIST = [CROWDSTRIKE, SPLUNK, DEFENDER, SENTINEL];
export const COLLECTOR_LIST_AI = [CROWDSTRIKE, SPLUNK];
export const PAYLOAD_TYPE_LIST_AI = ['DnsResolution', 'Command'];
