const express = require('express');
const router = express.Router();
const Module = require('../models/Module');

// OAI-PMH Provider endpoint
router.get('/', async (req, res) => {
  const verb = req.query.verb;
  const identifier = req.query.identifier;
  const metadataPrefix = req.query.metadataPrefix;
  const from = req.query.from;
  const until = req.query.until;
  const set = req.query.set;
  const resumptionToken = req.query.resumptionToken;

  try {
    switch (verb) {
      case 'Identify':
        return handleIdentify(req, res);

      case 'ListMetadataFormats':
        return handleListMetadataFormats(req, res, identifier);

      case 'ListSets':
        return handleListSets(req, res, resumptionToken);

      case 'ListIdentifiers':
        return handleListIdentifiers(req, res, metadataPrefix, from, until, set, resumptionToken);

      case 'ListRecords':
        return handleListRecords(req, res, metadataPrefix, from, until, set, resumptionToken);

      case 'GetRecord':
        return handleGetRecord(req, res, identifier, metadataPrefix);

      default:
        return sendOAIError(res, 'badVerb', 'Invalid or missing verb parameter');
    }
  } catch (error) {
    console.error('OAI-PMH error:', error);
    return sendOAIError(res, 'badArgument', 'Internal server error');
  }
});

// Handle Identify request
function handleIdentify(req, res) {
  const response = `<?xml version="1.0" encoding="UTF-8"?>
<OAI-PMH xmlns="http://www.openarchives.org/OAI/2.0/"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://www.openarchives.org/OAI/2.0/
                             http://www.openarchives.org/OAI/2.0/OAI-PMH.xsd">
  <responseDate>${new Date().toISOString()}</responseDate>
  <request verb="Identify">${getBaseURL(req)}</request>
  <Identify>
    <repositoryName>${process.env.COLLECTION_NAME || 'EdRepo Educational Repository'}</repositoryName>
    <baseURL>${getBaseURL(req)}</baseURL>
    <protocolVersion>2.0</protocolVersion>
    <adminEmail>${process.env.ADMIN_EMAIL || 'admin@example.com'}</adminEmail>
    <earliestDatestamp>2000-01-01T00:00:00Z</earliestDatestamp>
    <deletedRecord>no</deletedRecord>
    <granularity>YYYY-MM-DDThh:mm:ssZ</granularity>
    <description>
      <oai-identifier xmlns="http://www.openarchives.org/OAI/2.0/oai-identifier"
                      xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
                      xsi:schemaLocation="http://www.openarchives.org/OAI/2.0/oai-identifier
                                          http://www.openarchives.org/OAI/2.0/oai-identifier.xsd">
        <scheme>oai</scheme>
        <repositoryIdentifier>${req.get('host')}</repositoryIdentifier>
        <delimiter>:</delimiter>
        <sampleIdentifier>oai:${req.get('host')}:1</sampleIdentifier>
      </oai-identifier>
    </description>
  </Identify>
</OAI-PMH>`;

  res.set('Content-Type', 'application/xml; charset=utf-8');
  res.send(response);
}

// Handle ListMetadataFormats request
function handleListMetadataFormats(req, res, identifier) {
  const response = `<?xml version="1.0" encoding="UTF-8"?>
<OAI-PMH xmlns="http://www.openarchives.org/OAI/2.0/"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://www.openarchives.org/OAI/2.0/
                             http://www.openarchives.org/OAI/2.0/OAI-PMH.xsd">
  <responseDate>${new Date().toISOString()}</responseDate>
  <request verb="ListMetadataFormats"${identifier ? ` identifier="${identifier}"` : ''}>${getBaseURL(req)}</request>
  <ListMetadataFormats>
    <metadataFormat>
      <metadataPrefix>oai_dc</metadataPrefix>
      <schema>http://www.openarchives.org/OAI/2.0/oai_dc.xsd</schema>
      <metadataNamespace>http://www.openarchives.org/OAI/2.0/oai_dc/</metadataNamespace>
    </metadataFormat>
  </ListMetadataFormats>
</OAI-PMH>`;

  res.set('Content-Type', 'application/xml; charset=utf-8');
  res.send(response);
}

// Handle ListSets request
function handleListSets(req, res, resumptionToken) {
  const response = `<?xml version="1.0" encoding="UTF-8"?>
<OAI-PMH xmlns="http://www.openarchives.org/OAI/2.0/"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://www.openarchives.org/OAI/2.0/
                             http://www.openarchives.org/OAI/2.0/OAI-PMH.xsd">
  <responseDate>${new Date().toISOString()}</responseDate>
  <request verb="ListSets">${getBaseURL(req)}</request>
  <ListSets>
    <set>
      <setSpec>modules</setSpec>
      <setName>Educational Modules</setName>
    </set>
  </ListSets>
</OAI-PMH>`;

  res.set('Content-Type', 'application/xml; charset=utf-8');
  res.send(response);
}

// Handle ListIdentifiers request
async function handleListIdentifiers(req, res, metadataPrefix, from, until, set, resumptionToken) {
  if (!metadataPrefix || metadataPrefix !== 'oai_dc') {
    return sendOAIError(res, 'cannotDisseminateFormat', 'The metadata format is not supported');
  }

  try {
    const modules = await Module.getActive();
    let identifiers = '';

    modules.forEach(module => {
      identifiers += `
    <header>
      <identifier>oai:${req.get('host')}:${module.moduleID}</identifier>
      <datestamp>${new Date(module.lastModified || module.created).toISOString()}</datestamp>
      <setSpec>modules</setSpec>
    </header>`;
    });

    const response = `<?xml version="1.0" encoding="UTF-8"?>
<OAI-PMH xmlns="http://www.openarchives.org/OAI/2.0/"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://www.openarchives.org/OAI/2.0/
                             http://www.openarchives.org/OAI/2.0/OAI-PMH.xsd">
  <responseDate>${new Date().toISOString()}</responseDate>
  <request verb="ListIdentifiers" metadataPrefix="${metadataPrefix}">${getBaseURL(req)}</request>
  <ListIdentifiers>${identifiers}
  </ListIdentifiers>
</OAI-PMH>`;

    res.set('Content-Type', 'application/xml; charset=utf-8');
    res.send(response);
  } catch (error) {
    console.error('ListIdentifiers error:', error);
    sendOAIError(res, 'badArgument', 'Internal server error');
  }
}

// Handle ListRecords request
async function handleListRecords(req, res, metadataPrefix, from, until, set, resumptionToken) {
  if (!metadataPrefix || metadataPrefix !== 'oai_dc') {
    return sendOAIError(res, 'cannotDisseminateFormat', 'The metadata format is not supported');
  }

  try {
    const modules = await Module.getActiveWithAuthor();
    let records = '';

    modules.forEach(module => {
      records += `
    <record>
      <header>
        <identifier>oai:${req.get('host')}:${module.moduleID}</identifier>
        <datestamp>${new Date(module.lastModified || module.created).toISOString()}</datestamp>
        <setSpec>modules</setSpec>
      </header>
      <metadata>
        <oai_dc:dc
           xmlns:oai_dc="http://www.openarchives.org/OAI/2.0/oai_dc/"
           xmlns:dc="http://purl.org/dc/elements/1.1/"
           xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
           xsi:schemaLocation="http://www.openarchives.org/OAI/2.0/oai_dc/
                               http://www.openarchives.org/OAI/2.0/oai_dc.xsd">
          <dc:title>${escapeXml(module.title)}</dc:title>
          <dc:creator>${escapeXml(module.firstName + ' ' + module.lastName)}</dc:creator>
          <dc:description>${escapeXml(module.description || '')}</dc:description>
          <dc:date>${new Date(module.created).toISOString().split('T')[0]}</dc:date>
          <dc:type>${escapeXml(module.type || 'Educational Module')}</dc:type>
          <dc:identifier>${getBaseURL(req, false)}/modules/${module.moduleID}</dc:identifier>
          <dc:language>en</dc:language>
        </oai_dc:dc>
      </metadata>
    </record>`;
    });

    const response = `<?xml version="1.0" encoding="UTF-8"?>
<OAI-PMH xmlns="http://www.openarchives.org/OAI/2.0/"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://www.openarchives.org/OAI/2.0/
                             http://www.openarchives.org/OAI/2.0/OAI-PMH.xsd">
  <responseDate>${new Date().toISOString()}</responseDate>
  <request verb="ListRecords" metadataPrefix="${metadataPrefix}">${getBaseURL(req)}</request>
  <ListRecords>${records}
  </ListRecords>
</OAI-PMH>`;

    res.set('Content-Type', 'application/xml; charset=utf-8');
    res.send(response);
  } catch (error) {
    console.error('ListRecords error:', error);
    sendOAIError(res, 'badArgument', 'Internal server error');
  }
}

// Handle GetRecord request
async function handleGetRecord(req, res, identifier, metadataPrefix) {
  if (!identifier) {
    return sendOAIError(res, 'badArgument', 'Missing identifier parameter');
  }

  if (!metadataPrefix || metadataPrefix !== 'oai_dc') {
    return sendOAIError(res, 'cannotDisseminateFormat', 'The metadata format is not supported');
  }

  try {
    const moduleId = identifier.split(':').pop();
    const module = await Module.findByIdWithAuthor(moduleId);

    if (!module || !module.active) {
      return sendOAIError(res, 'idDoesNotExist', 'The specified identifier does not exist');
    }

    const response = `<?xml version="1.0" encoding="UTF-8"?>
<OAI-PMH xmlns="http://www.openarchives.org/OAI/2.0/"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://www.openarchives.org/OAI/2.0/
                             http://www.openarchives.org/OAI/2.0/OAI-PMH.xsd">
  <responseDate>${new Date().toISOString()}</responseDate>
  <request verb="GetRecord" identifier="${identifier}" metadataPrefix="${metadataPrefix}">${getBaseURL(req)}</request>
  <GetRecord>
    <record>
      <header>
        <identifier>${identifier}</identifier>
        <datestamp>${new Date(module.lastModified || module.created).toISOString()}</datestamp>
        <setSpec>modules</setSpec>
      </header>
      <metadata>
        <oai_dc:dc
           xmlns:oai_dc="http://www.openarchives.org/OAI/2.0/oai_dc/"
           xmlns:dc="http://purl.org/dc/elements/1.1/"
           xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
           xsi:schemaLocation="http://www.openarchives.org/OAI/2.0/oai_dc/
                               http://www.openarchives.org/OAI/2.0/oai_dc.xsd">
          <dc:title>${escapeXml(module.title)}</dc:title>
          <dc:creator>${escapeXml(module.firstName + ' ' + module.lastName)}</dc:creator>
          <dc:description>${escapeXml(module.description || '')}</dc:description>
          <dc:date>${new Date(module.created).toISOString().split('T')[0]}</dc:date>
          <dc:type>${escapeXml(module.type || 'Educational Module')}</dc:type>
          <dc:identifier>${getBaseURL(req, false)}/modules/${module.moduleID}</dc:identifier>
          <dc:language>en</dc:language>
        </oai_dc:dc>
      </metadata>
    </record>
  </GetRecord>
</OAI-PMH>`;

    res.set('Content-Type', 'application/xml; charset=utf-8');
    res.send(response);
  } catch (error) {
    console.error('GetRecord error:', error);
    sendOAIError(res, 'badArgument', 'Internal server error');
  }
}

// Helper functions
function getBaseURL(req, includeOai = true) {
  const protocol = req.secure || req.get('x-forwarded-proto') === 'https' ? 'https' : 'http';
  const baseUrl = `${protocol}://${req.get('host')}`;
  return includeOai ? `${baseUrl}/oai` : baseUrl;
}

function escapeXml(unsafe) {
  if (!unsafe) return '';
  return unsafe.toString()
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;")
    .replace(/'/g, "&#039;");
}

function sendOAIError(res, code, message) {
  const response = `<?xml version="1.0" encoding="UTF-8"?>
<OAI-PMH xmlns="http://www.openarchives.org/OAI/2.0/"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://www.openarchives.org/OAI/2.0/
                             http://www.openarchives.org/OAI/2.0/OAI-PMH.xsd">
  <responseDate>${new Date().toISOString()}</responseDate>
  <request>${getBaseURL()}</request>
  <error code="${code}">${message}</error>
</OAI-PMH>`;

  res.set('Content-Type', 'application/xml; charset=utf-8');
  res.status(400).send(response);
}

module.exports = router;