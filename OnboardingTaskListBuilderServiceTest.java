console.log('PAIR LIST', field.key, {
  snapshot: field.values.snapshot.map(entry => entry.key),
  portal: field.values.portal.map(entry => entry.key),
  core: field.values.core.map(entry => entry.key),
  clip: field.values.clip.map(entry => entry.key),
});
