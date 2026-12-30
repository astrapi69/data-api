/**
 * The MIT License
 *
 * Copyright (C) 2018 Asterios Raptis
 *
 * Permission is hereby granted, free of charge, to any person obtaining
 * a copy of this software and associated documentation files (the
 * "Software"), to deal in the Software without restriction, including
 * without limitation the rights to use, copy, modify, merge, publish,
 * distribute, sublicense, and/or sell copies of the Software, and to
 * permit persons to whom the Software is furnished to do so, subject to
 * the following conditions:
 *
 * The above copyright notice and this permission notice shall be
 * included in all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
 * MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE
 * LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION
 * OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION
 * WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package io.github.astrapi69.data.traceable;

import java.io.Serializable;

import io.github.astrapi69.data.creatable.ByCreatable;
import io.github.astrapi69.data.deletable.ByDeletable;
import io.github.astrapi69.data.identifiable.Identifiable;
import io.github.astrapi69.data.modifiable.ByLastModified;
import io.github.astrapi69.data.versionable.Versionable;

/**
 * The interface {@link IdentifiableTraceableVersionable} is a combination of the interfaces
 * {@link Identifiable},{@link ByCreatable}, {@link ByLastModified}, {@link ByDeletable} and
 * {@link Versionable}.
 *
 * @param <T>
 *            the generic type of time measurement
 * @param <U>
 *            the generic type of the user or account
 *
 * @param <PK>
 *            the generic type of the technical primary key
 */
public interface IdentifiableTraceableVersionable<PK extends Serializable, T, U>
	extends
		Identifiable<PK>,
		ByCreatable<T, U>,
		ByLastModified<T, U>,
		ByDeletable<T, U>,
		Versionable
{
}
